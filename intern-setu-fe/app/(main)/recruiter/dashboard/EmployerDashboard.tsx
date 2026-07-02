"use client";

import { callBackend } from "@/actions/backend-proxy";
import Card from "@/components/ui/Card";
import Tag from "@/components/ui/Tag";
import { Briefcase, CalendarCheck2, ClipboardCheck, Loader2 } from "lucide-react";
import { useEffect, useState } from "react";

type EmployerDashboardResponse = {
    internshipsTotal: number;
    internshipsLive: number;
    internshipsPending: number;
    internshipsClosed: number;
    applicationsTotal: number;
    applicationsShortlisted: number;
    applicationsInterviewing: number;
    applicationsSelected: number;
    applicationsRejected: number;
    interviewsTotal: number;
    interviewsScheduled: number;
    interviewsCompleted: number;
    interviewsCancelled: number;
};

type DashboardProps = {
    title?: string;
};

type InternshipPreview = {
    id: number | string;
    title: string;
    status: string;
    location: string;
    deadline: string;
};

type InterviewPreview = {
    id: number | string;
    title: string;
    scheduleStatus: string;
    startTime: string;
};

const EmployerDashboard = ({ title = "Recruiter Dashboard" }: DashboardProps) => {
    const [loading, setLoading] = useState(true);
    const [summary, setSummary] = useState<EmployerDashboardResponse | null>(null);
    const [recentInternships, setRecentInternships] = useState<InternshipPreview[]>([]);
    const [upcomingInterviews, setUpcomingInterviews] = useState<InterviewPreview[]>([]);

    useEffect(() => {
        const load = async () => {
            try {
                setLoading(true);
                const [summaryRes, internshipsRes, interviewsRes] = await Promise.all([
                    callBackend("/employer/dashboard"),
                    callBackend("/employer/internship"),
                    callBackend("/employer/interview"),
                ]);

                if (summaryRes.success) {
                    setSummary(summaryRes.data);
                }

                if (internshipsRes.success && Array.isArray(internshipsRes.data)) {
                    const sorted = [...internshipsRes.data].sort(
                        (a, b) => new Date(b.startDate).getTime() - new Date(a.startDate).getTime()
                    );
                    setRecentInternships(sorted.slice(0, 5));
                }

                if (interviewsRes.success && Array.isArray(interviewsRes.data)) {
                    const sorted = [...interviewsRes.data].sort(
                        (a, b) => new Date(a.startTime).getTime() - new Date(b.startTime).getTime()
                    );
                    setUpcomingInterviews(sorted.slice(0, 5));
                }
            } finally {
                setLoading(false);
            }
        };

        load();
    }, []);

    if (loading) {
        return (
            <div className="flex items-center gap-2 text-neutral-500">
                <Loader2 className="w-4 h-4 animate-spin" />
                <span>Loading dashboard...</span>
            </div>
        );
    }

    return (
        <div className="space-y-6">
            <h1 className="text-xl font-bold">{title}</h1>

            <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-4">
                <Card className="p-4">
                    <p className="text-sm text-neutral-500">Total Internships</p>
                    <p className="text-2xl font-bold">{summary?.internshipsTotal ?? 0}</p>
                </Card>
                <Card className="p-4">
                    <p className="text-sm text-neutral-500">Applications In Pipeline</p>
                    <p className="text-2xl font-bold">{summary?.applicationsTotal ?? 0}</p>
                </Card>
                <Card className="p-4">
                    <p className="text-sm text-neutral-500">Scheduled Interviews</p>
                    <p className="text-2xl font-bold">{summary?.interviewsScheduled ?? 0}</p>
                </Card>
                <Card className="p-4">
                    <p className="text-sm text-neutral-500">Selected Candidates</p>
                    <p className="text-2xl font-bold">{summary?.applicationsSelected ?? 0}</p>
                </Card>
            </div>

            <div className="grid grid-cols-1 lg:grid-cols-2 gap-4">
                <Card className="p-4">
                    <div className="flex items-center gap-2 mb-3">
                        <Briefcase className="w-4 h-4" />
                        <h2 className="font-semibold">Internship Breakdown</h2>
                    </div>
                    <div className="flex flex-wrap gap-2 text-sm">
                        <Tag size="sm">Live: {summary?.internshipsLive ?? 0}</Tag>
                        <Tag size="sm">Pending: {summary?.internshipsPending ?? 0}</Tag>
                        <Tag size="sm">Closed: {summary?.internshipsClosed ?? 0}</Tag>
                    </div>
                </Card>

                <Card className="p-4">
                    <div className="flex items-center gap-2 mb-3">
                        <ClipboardCheck className="w-4 h-4" />
                        <h2 className="font-semibold">Application Breakdown</h2>
                    </div>
                    <div className="flex flex-wrap gap-2 text-sm">
                        <Tag size="sm">Shortlisted: {summary?.applicationsShortlisted ?? 0}</Tag>
                        <Tag size="sm">Interviewing: {summary?.applicationsInterviewing ?? 0}</Tag>
                        <Tag size="sm">Rejected: {summary?.applicationsRejected ?? 0}</Tag>
                    </div>
                </Card>
            </div>

            <div className="grid grid-cols-1 lg:grid-cols-2 gap-4">
                <Card className="p-4">
                    <h2 className="font-semibold mb-3">Recent Internships</h2>
                    <div className="space-y-2">
                        {recentInternships.length === 0 && <p className="text-sm text-neutral-500">No internships found.</p>}
                        {recentInternships.map((item) => (
                            <div key={item.id} className="flex items-center justify-between border-b border-neutral-300 dark:border-neutral-700 pb-2">
                                <div>
                                    <p className="font-medium">{item.title}</p>
                                    <p className="text-xs text-neutral-500">{item.location.replace("_", " ")} | Deadline: {item.deadline}</p>
                                </div>
                                <Tag size="sm">{item.status}</Tag>
                            </div>
                        ))}
                    </div>
                </Card>

                <Card className="p-4">
                    <div className="flex items-center gap-2 mb-3">
                        <CalendarCheck2 className="w-4 h-4" />
                        <h2 className="font-semibold">Upcoming Interviews</h2>
                    </div>
                    <div className="space-y-2">
                        {upcomingInterviews.length === 0 && <p className="text-sm text-neutral-500">No interviews found.</p>}
                        {upcomingInterviews.map((item) => (
                            <div key={item.id} className="flex items-center justify-between border-b border-neutral-300 dark:border-neutral-700 pb-2">
                                <div>
                                    <p className="font-medium">{item.title}</p>
                                    <p className="text-xs text-neutral-500">{new Date(item.startTime).toLocaleString()}</p>
                                </div>
                                <Tag size="sm">{item.scheduleStatus}</Tag>
                            </div>
                        ))}
                    </div>
                </Card>
            </div>
        </div>
    );
};

export default EmployerDashboard;
