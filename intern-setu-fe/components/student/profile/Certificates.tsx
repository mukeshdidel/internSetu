"use client"
import Button from "@/components/ui/Button"
import Card from "@/components/ui/Card"
import Tag from "@/components/ui/Tag"
import { Certificate } from "@/lib/features/profile/profileSlice"
import { Award, ExternalLink } from "lucide-react"
import Link from "next/link"
import { useState } from "react"
import AddCertificateModel from "./AddCertificateModel"



const Certificates = ({certificates}: {certificates: Certificate[]}) => {

    const [isModalOpen, setIsModalOpen] = useState(false);



  return (
    <Card className="p-4 md:p-8 border border-neutral-300 dark:border-neutral-600">

        {
            isModalOpen && <AddCertificateModel onClose={() => setIsModalOpen(false)} />
        }
        <div className='flex justify-between items-center '> 

            <h3 className="text-xl ">
                certificates
            </h3>
            <div className="">
                { 
                    <Button variant="secondary" className='px-4' onClick={()=>setIsModalOpen(true)}>
                        + Add New Certificate
                    </Button>
                }
            </div>
        </div>


        <div className="grid grid-cols-1 xl:grid-cols-2 gap-4">
            {certificates.map((cert) => (
            <Card
                key={cert.id}
                className="flex justify-between items-center rounded-2xl p-6 bg-neutral-300 border-neutral-200 dark:bg-neutral-700 dark:border-neutral-600"
            >
                <div className="flex items-center gap-4">
                    <h4 className="font-bold text-sm dark:text-white">
                    {cert.name}
                    </h4>
                    <p className="text-xs text-gray-400">
                    {cert.issuedBy} • {cert.issuedDate}
                    </p>
                </div>

                <Link href={cert.url} target="_blank">
                    <Tag>
                        <ExternalLink className="size-4" />
                    </Tag>
                </Link>
            </Card>
            ))}
        </div>
    </Card>
  )
}

export default Certificates