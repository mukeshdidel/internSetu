"use client";

import { callBackend } from "@/actions/backend-proxy";
import Card from "@/components/ui/Card";
import Tag from "@/components/ui/Tag";
import { Building2, Loader2, ShieldCheck } from "lucide-react";
import { useEffect, useState } from "react";

type TpoDashboardResponse = {
    internshipsTotal: number;
    internshipsLive: number;
    internshipsPending: number;
    internshipsClosed: number;
    companyRequestsTotal: number;
    companyRequestsPending: number;
    companyRequestsApproved: number;
    companyRequestsRejected: number;
    companyRequestsBlacklisted: number;
};

type CompanyRequestPreview = {
    id: number | string;
    status: string;
    company: {
        name: string;
    };
};

const TpoDashboard = () => {
    const [loading, setLoading] = useState(true);
    const [summary, setSummary] = useState<TpoDashboardResponse | null>(null);
    const [recentRequests, setRecentRequests] = useState<CompanyRequestPreview[]>([]);

    useEffect(() => {
        const load = async () => {
            try {
                setLoading(true);
                const [summaryRes, companyRes] = await Promise.all([
                    callBackend("/tpo/dashboard"),
                    callBackend("/tpo/company"),
                ]);

                if (summaryRes.success) {
                    setSummary(summaryRes.data);
                }

                if (companyRes.success && Array.isArray(companyRes.data)) {
                    setRecentRequests(companyRes.data.slice(0, 6));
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
            <h1 className="text-xl font-bold">TPO Dashboard</h1>

            <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-4">
                <Card className="p-4">
                    <p className="text-sm text-neutral-500">Total Internships</p>
                    <p className="text-2xl font-bold">{summary?.internshipsTotal ?? 0}</p>
                </Card>
                <Card className="p-4">
                    <p className="text-sm text-neutral-500">Live Internships</p>
                    <p className="text-2xl font-bold">{summary?.internshipsLive ?? 0}</p>
                </Card>
                <Card className="p-4">
                    <p className="text-sm text-neutral-500">Company Requests</p>
                    <p className="text-2xl font-bold">{summary?.companyRequestsTotal ?? 0}</p>
                </Card>
                <Card className="p-4">
                    <p className="text-sm text-neutral-500">Pending Verifications</p>
                    <p className="text-2xl font-bold">{summary?.companyRequestsPending ?? 0}</p>
                </Card>
            </div>

            <div className="grid grid-cols-1 lg:grid-cols-2 gap-4">
                <Card className="p-4">
                    <div className="flex items-center gap-2 mb-3">
                        <Building2 className="w-4 h-4" />
                        <h2 className="font-semibold">Internship Status</h2>
                    </div>
                    <div className="flex flex-wrap gap-2 text-sm">
                        <Tag size="sm">Live: {summary?.internshipsLive ?? 0}</Tag>
                        <Tag size="sm">Pending: {summary?.internshipsPending ?? 0}</Tag>
                        <Tag size="sm">Closed: {summary?.internshipsClosed ?? 0}</Tag>
                    </div>
                </Card>

                <Card className="p-4">
                    <div className="flex items-center gap-2 mb-3">
                        <ShieldCheck className="w-4 h-4" />
                        <h2 className="font-semibold">Company Verification Status</h2>
                    </div>
                    <div className="flex flex-wrap gap-2 text-sm">
                        <Tag size="sm">Approved: {summary?.companyRequestsApproved ?? 0}</Tag>
                        <Tag size="sm">Rejected: {summary?.companyRequestsRejected ?? 0}</Tag>
                        <Tag size="sm">Blacklisted: {summary?.companyRequestsBlacklisted ?? 0}</Tag>
                    </div>
                </Card>
            </div>

            <Card className="p-4">
                <h2 className="font-semibold mb-3">Recent Company Requests</h2>
                <div className="space-y-2">
                    {recentRequests.length === 0 && <p className="text-sm text-neutral-500">No company requests found.</p>}
                    {recentRequests.map((item) => (
                        <div key={item.id} className="flex items-center justify-between border-b border-neutral-300 dark:border-neutral-700 pb-2">
                            <p className="font-medium">{item.company?.name ?? "Company"}</p>
                            <Tag size="sm">{item.status}</Tag>
                        </div>
                    ))}
                </div>
            </Card>
        </div>
    );
};

export default TpoDashboard;
