import { RootState } from "@/lib/store";
import { createSlice, PayloadAction } from "@reduxjs/toolkit";


export interface EmployerCompanyVerification {
  college: {
    address: string | null,
    emailDomain: string | null,
    id: number,
    name: string,
    website: string | null,
  },
  docs: string | null,
  status: "APPROVED" | "PENDING" | "REJECTED" | "BLACKLISTED",
  text: string | null,
}



interface EmployerState {
    companyVerifications: EmployerCompanyVerification[];
}

const initialState: EmployerState = {
    companyVerifications: [],
}

const employerSlice = createSlice({
    name: "employer",
    initialState: initialState,
    reducers: {
        setCompanyVerifications(state, action: PayloadAction<EmployerCompanyVerification[]>) {
            state.companyVerifications = action.payload;
        },
        addCompanyVerification(state, action: PayloadAction<EmployerCompanyVerification>) {
            state.companyVerifications.push(action.payload);
        }
    },
})

export const selectEmployer = (state: RootState ) => state.employer;
export const selectCompanyVerifications = (state: RootState) => state.employer.companyVerifications;


export const { 
    setCompanyVerifications,
    addCompanyVerification
} = employerSlice.actions;

export default employerSlice.reducer;