"use client";

import { callBackend } from "@/actions/backend-proxy";
import Card from "@/components/ui/Card";
import Tag from "@/components/ui/Tag";
import { CheckCheck, GraduationCap, Loader2 } from "lucide-react";
import { useEffect, useState } from "react";

type TeacherDashboardResponse = {
    internshipsVisible: number;
    applicationsTotal: number;
    applicationsApproved: number;
    applicationsPendingReview: number;
    applicationsRejected: number;
};

type TeacherApplicationPreview = {
    id: number | string;
    isApproved: boolean;
    reviewNote?: string;
    student: {
        name: string;
    };
    internship: {
        title: string;
    };
};

const TeacherDashboard = () => {
    const [loading, setLoading] = useState(true);
    const [summary, setSummary] = useState<TeacherDashboardResponse | null>(null);
    const [recentApplications, setRecentApplications] = useState<TeacherApplicationPreview[]>([]);

    useEffect(() => {
        const load = async () => {
            try {
                setLoading(true);
                const [summaryRes, applicationsRes] = await Promise.all([
                    callBackend("/teacher/dashboard"),
                    callBackend("/teacher/application"),
                ]);

                if (summaryRes.success) {
                    setSummary(summaryRes.data);
                }

                if (applicationsRes.success && Array.isArray(applicationsRes.data)) {
                    setRecentApplications(applicationsRes.data.slice(0, 6));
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
            <h1 className="text-xl font-bold">Teacher Dashboard</h1>

            <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-4">
                <Card className="p-4">
                    <p className="text-sm text-neutral-500">Visible Internships</p>
                    <p className="text-2xl font-bold">{summary?.internshipsVisible ?? 0}</p>
                </Card>
                <Card className="p-4">
                    <p className="text-sm text-neutral-500">Applications to Review</p>
                    <p className="text-2xl font-bold">{summary?.applicationsTotal ?? 0}</p>
                </Card>
                <Card className="p-4">
                    <p className="text-sm text-neutral-500">Approved</p>
                    <p className="text-2xl font-bold">{summary?.applicationsApproved ?? 0}</p>
                </Card>
                <Card className="p-4">
                    <p className="text-sm text-neutral-500">Pending Review</p>
                    <p className="text-2xl font-bold">{summary?.applicationsPendingReview ?? 0}</p>
                </Card>
            </div>

            <Card className="p-4">
                <div className="flex items-center gap-2 mb-3">
                    <CheckCheck className="w-4 h-4" />
                    <h2 className="font-semibold">Review Snapshot</h2>
                </div>
                <div className="flex flex-wrap gap-2 text-sm">
                    <Tag size="sm">Approved: {summary?.applicationsApproved ?? 0}</Tag>
                    <Tag size="sm">Pending: {summary?.applicationsPendingReview ?? 0}</Tag>
                    <Tag size="sm">Rejected: {summary?.applicationsRejected ?? 0}</Tag>
                </div>
            </Card>

            <Card className="p-4">
                <div className="flex items-center gap-2 mb-3">
                    <GraduationCap className="w-4 h-4" />
                    <h2 className="font-semibold">Recent Student Applications</h2>
                </div>
                <div className="space-y-2">
                    {recentApplications.length === 0 && <p className="text-sm text-neutral-500">No applications found.</p>}
                    {recentApplications.map((item) => (
                        <div key={item.id} className="flex items-center justify-between border-b border-neutral-300 dark:border-neutral-700 pb-2">
                            <div>
                                <p className="font-medium">{item.student?.name ?? "Student"}</p>
                                <p className="text-xs text-neutral-500">{item.internship?.title ?? "Internship"}</p>
                            </div>
                            <Tag size="sm">{item.isApproved ? "APPROVED" : "PENDING"}</Tag>
                        </div>
                    ))}
                </div>
            </Card>
        </div>
    );
};

export default TeacherDashboard;
