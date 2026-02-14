"use client";

import { X } from "lucide-react";
import Card from "@/components/ui/Card";
import Button from "@/components/ui/Button";

interface ScheduleInterviewModalProps {
    isOpen: boolean;
    interviewDate: string;
    interviewTime: string;
    interviewNotes: string;
    isLoading: boolean;
    onClose: () => void;
    onSchedule: () => void;
    onDateChange: (date: string) => void;
    onTimeChange: (time: string) => void;
    onNotesChange: (notes: string) => void;
}

const ScheduleInterviewModal = ({
    isOpen,
    interviewDate,
    interviewTime,
    interviewNotes,
    isLoading,
    onClose,
    onSchedule,
    onDateChange,
    onTimeChange,
    onNotesChange
}: ScheduleInterviewModalProps) => {
    if (!isOpen) return null;

    return (
        <div className="fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center z-50 p-4">
            <Card className="w-full max-w-md p-6">
                <div className="flex justify-between items-center mb-6">
                    <h2 className="text-lg font-bold">Schedule Interview</h2>
                    <button
                        onClick={onClose}
                        className="p-1 hover:bg-neutral-100 dark:hover:bg-neutral-800 rounded"
                    >
                        <X className="w-5 h-5" />
                    </button>
                </div>

                <div className="space-y-4">
                    <div>
                        <label className="block text-xs text-neutral-600 dark:text-neutral-400 mb-1">
                            Interview Date
                        </label>
                        <input
                            type="date"
                            value={interviewDate}
                            onChange={(e) => onDateChange(e.target.value)}
                            className="w-full px-3 py-2 rounded-lg border border-neutral-300 dark:border-neutral-600 bg-white dark:bg-neutral-800 text-sm"
                        />
                    </div>

                    <div>
                        <label className="block text-xs text-neutral-600 dark:text-neutral-400 mb-1">
                            Interview Time
                        </label>
                        <input
                            type="time"
                            value={interviewTime}
                            onChange={(e) => onTimeChange(e.target.value)}
                            className="w-full px-3 py-2 rounded-lg border border-neutral-300 dark:border-neutral-600 bg-white dark:bg-neutral-800 text-sm"
                        />
                    </div>

                    <div>
                        <label className="block text-xs text-neutral-600 dark:text-neutral-400 mb-1">
                            Meeting Details (Optional)
                        </label>
                        <textarea
                            value={interviewNotes}
                            onChange={(e) => onNotesChange(e.target.value)}
                            placeholder="Add meeting link, instructions, or other details..."
                            className="w-full px-3 py-2 rounded-lg border border-neutral-300 dark:border-neutral-600 bg-white dark:bg-neutral-800 text-sm resize-none"
                            rows={3}
                        />
                    </div>

                    <Button
                        onClick={onSchedule}
                        disabled={!interviewDate || !interviewTime || isLoading}
                        className="w-full text-sm bg-green-600 hover:bg-green-700"
                        size="md"
                    >
                        {isLoading ? "Scheduling..." : "Schedule Interview"}
                    </Button>
                </div>
            </Card>
        </div>
    );
};

export default ScheduleInterviewModal;
