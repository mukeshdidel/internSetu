import { RootState } from "@/lib/store";
import { createSlice, PayloadAction } from "@reduxjs/toolkit";


export interface HrCollegeState {
    id: string | number;
    name: string;
    address: string | null;
    website: string | null;
    emailDomain: string | null;
    docs: string | null;
    status: "PENDING" | "APPROVED" | "REJECTED" | "BLACKLISTED";
    text: string | null;
}

interface HrState {
    colleges: HrCollegeState[];
}

const initialState: HrState = {
    colleges: [],
}

const employerSlice = createSlice({
    name: "employer",
    initialState: initialState,
    reducers: {
        setColleges(state, action: PayloadAction<HrCollegeState[]>) {
            state.colleges = action.payload;
        },
        addCollege(state, action: PayloadAction<HrCollegeState>) {
            state.colleges.push(action.payload);
        }
    },
})

export const selectEmployer = (state: RootState ) => state.employer;
export const selectHrColleges = (state: RootState) => state.employer.colleges;


export const { 
    setColleges,
    addCollege
} = employerSlice.actions;

export default employerSlice.reducer;