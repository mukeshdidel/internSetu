export type InterviewType = "TECHNICAL" | "HR" | "MANAGERIAL" | "PRE_PLACEMENT" | "ONLINE_TEST";

export type ScheduleStatus = "SCHEDULED" | "COMPLETED" | "CANCELLED";

export interface StudentInterviewApplicationSummary {
    id?: number | string;
    internshipTitle?: string;
    internship?: {
        title?: string;
    };
    studentName?: string;
    studentEmail?: string;
    student?: {
        name?: string;
        email?: string;
    };
    [key: string]: unknown;
}

export interface StudentInterviewResponse {
    id: number;
    application: StudentInterviewApplicationSummary;
    title: string;
    interviewType: InterviewType;
    startTime: string;
    endTime: string;
    meetingLink: string;
    meetingNotes: string;
    scheduleStatus: ScheduleStatus;
    createdAt: string;
}