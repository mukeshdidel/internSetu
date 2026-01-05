"use client"

import { callBackend } from "@/actions/backend-proxy"
import Button from "@/components/ui/Button"
import Card from "@/components/ui/Card"
import { selectHrColleges, setColleges } from "@/lib/features/employer/employerSlice"
import { useAppDispatch, useAppSelector } from "@/lib/hooks"
import { Plus, MoreVertical, Globe, MapPin, CheckCircle2, Clock, XCircle, ShieldCheck, Link2} from "lucide-react"
import { useEffect, useMemo, useState } from "react"
import AddCollegeModal from "./AddCollegeModal"
import Tag from "@/components/ui/Tag"
import Link from "next/link"

const statusConfig: Record<string, { icon: any, color: string, bg: string }> = {
  APPROVED: { icon: ShieldCheck, color: "text-blue-500", bg: "bg-blue-500" },
  PENDING: { icon: Clock, color: "text-neutral-400", bg: "bg-neutral-500" },
  REJECTED: { icon: XCircle, color: "text-red-500", bg: "bg-red-500" },
}

const EmployerColleges = ({ showAddButton = false }: { showAddButton?: boolean }) => {
  const [showAddModal, setShowAddModal] = useState(false)
  const [filter, setFilter] = useState("ALL")
  const colleges = useAppSelector(selectHrColleges)
  const dispatch = useAppDispatch()

  const filteredColleges = useMemo(() => {
    if (filter === "ALL") return colleges
    return colleges.filter(c => c.status === filter)
  }, [colleges, filter])

  const fetchColleges = async () => {
    try {
      const res = await callBackend("/employer/college")
      if (res.success) dispatch(setColleges(res.data))
    } catch (error) { console.error(error) }
  }

  useEffect(() => { fetchColleges() }, [dispatch])

  return (
    <div className="">
      {showAddModal && <AddCollegeModal onClose={() => setShowAddModal(false)} />}

      <div className="flex flex-col md:flex-row md:items-center justify-between mb-6 gap-4">
        <h1 className="text-xl font-bold">Partner Colleges</h1>
        {showAddButton && (
          <Button onClick={() => setShowAddModal(true)} className="flex gap-2">
            <Plus /> Request College
          </Button>
        )}
      </div>

      <div className="flex gap-3 mb-8 overflow-x-auto no-scrollbar">
        {["ALL", "APPROVED", "PENDING", "REJECTED"].map((f) => (
          <button
            key={f}
            onClick={() => setFilter(f)}
            className={`px-3 py-1.5 rounded-lg text-sm font-medium transition-all ${
              filter === f 
              ? "bg-black text-white dark:bg-white dark:text-black" 
              : "bg-neutral-100 dark:bg-neutral-800 hover:bg-neutral-200 dark:hover:bg-neutral-700"
            }`}
          >
            {f}
          </button>
        ))}
      </div>

      <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 xl:grid-cols-4 gap-x-4 gap-y-10">
        {filteredColleges.map((college) => {
          const StatusIcon = statusConfig[college.status]?.icon || Clock
          
          return (
            <Card key={college.id} className="flex flex-col gap-3">
              <div className="relative aspect-video rounded-xl bg-neutral-50 dark:bg-neutral-900 border border-neutral-200 dark:border-neutral-800 p-4 flex flex-col justify-between group-hover:border-neutral-400 transition-colors shadow-sm">
                <div>
                  <div className="flex justify-between items-start">
                    <h2 className="text-xl flex gap-2 font-semibold px-1">
                        <span>
                            {college.name}
                        </span> 
                        <p className="flex items-center text-neutral-600 dark:text-neutral-400 gap-2 text-xs">
                            {college.emailDomain}
                        </p>
                    </h2>
                    <Tag>{college.status}</Tag>
                  </div>
                  <div className="mt-2 space-y-2">
                    <p className="flex items-center text-neutral-600 dark:text-neutral-400 gap-2">
                       <MapPin /> 
                       <span>{college.address}</span>
                    </p>
                    {college.website && (
                        <div className="flex items-center text-neutral-600 dark:text-neutral-400 gap-2">
                            <Globe />
                            <Link 
                                className="group/link flex items-center gap-1.5 text-sm text-blue-600 dark:text-blue-400 hover:underline decoration-blue-500/30 underline-offset-4 transition-all"
                                target="_blank"
                                href={college.website}
                            >
                            {college.website.replace(/^https?:\/\/(www\.)?/, '')}
                            </Link>
                        </div>
                    )}
                    {college.docs && (
                        <div className="flex items-center text-neutral-600 dark:text-neutral-400 gap-2">
                            <Link2 />
                            <Link 
                                className="group/link flex items-center gap-1.5 text-sm text-blue-600 dark:text-blue-400 hover:underline decoration-blue-500/30 underline-offset-4 transition-all"
                                target="_blank"
                                href={college.docs}
                            >
                            View Documents
                            </Link>
                        </div>
                    )}
                    {
                        college.text && (<div className="mt-2 p-3 bg-neutral-100 dark:bg-neutral-800 rounded-lg border border-neutral-200 dark:border-neutral-700">
                            <p className="text-sm text-neutral-700 dark:text-neutral-300 italic">"{college.text}"</p>
                        </div>)
                    }
                  </div>
                </div>
              </div>
            </Card>
          )
        })}
      </div>
    </div>
  )
}

export default EmployerColleges