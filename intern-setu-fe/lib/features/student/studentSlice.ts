import { createSlice } from "@reduxjs/toolkit";
import { init } from "next/dist/compiled/webpack/webpack";

export interface StudentInternshipsProps {
    id: number | string;
    company: {
      id: number | string;
      name: string;
      logoUrl: string;
      websiteUrl: string;
      location: string;
      description: string;
      industryType: string;
      isVerified: boolean;
      hrEmail: string;
      linkedinProfile: string;
    }
    title: string;
    description: string;
    salary: number;
    location: "REMOTE" | "ON_SITE" | "HYBRID";
    duration: string;
    startDate: string;
    deadline: string;
    requiredSkills: {
        id: number | string;
        name: string;
    }[];
    applicationQuestions: string[];
}


export interface StudentState {
    studentInternships: StudentInternshipsProps[];
}

const initialState: StudentState = {
    studentInternships: [],
}

const studentSlice = createSlice({
    name: "student",
    initialState: initialState,
    reducers: {
        setStudentInternships(state, action) {
            state.studentInternships = action.payload;
        },
    },
})

export const { setStudentInternships } = studentSlice.actions;
export default studentSlice.reducer;

export const selectStudentInternships = (state: { student: StudentState }) => state.student.studentInternships;

export const selectStudentInternshipById = (internshipId: number | string) => (state: { student: StudentState }) => {
    return state.student.studentInternships.find(internship => internship.id === internshipId);
};