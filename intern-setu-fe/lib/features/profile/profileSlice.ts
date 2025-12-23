import { RootState } from '@/lib/store';
import { createSlice, PayloadAction } from '@reduxjs/toolkit'


export type UserRole = "STUDENT" | "TEACHER" | "TPO" | "SUPER_ADMIN" | "COLLEGE_ADMIN" | "HR" | "RECRUITER";    

export interface Skill {
  id: number;
  name: string;
}

export interface Project {
  id: number;
  name: string;
  description: string;
}

export interface Certificate {
  id: number;
  name: string;
  issuedBy: string;
  issuedDate: string; 
  url: string;
}

export interface SocialMediaPlatform {
  id: number;
  name: string;
  iconUrl: string;
}

export interface StudentSocialLinks {
  id: number;
  socialMediaPlatform: SocialMediaPlatform;
  link: string;
}

export interface StudentProfile {
  id: number;
  prn: string;
  phoneNumber: string | null;
  gender: string | null;
  dateOfBirth: string | null;
  graduationYear: string | null;
  course: string | null;
  branch: string | null;
  panel: string | null;
  about: string | null;
  resumeLink: string | null;
  skills: Skill[];
  projects: Project[];
  certificates: Certificate[];
  socials: StudentSocialLinks[];
}


export interface Profile {
    id: number;
    email: string;
    isActive: boolean;
    role: UserRole;
    profile: StudentProfile | null;
}



const initialState: Profile = {
    id: 0,
    email: "",
    isActive: false,
    role: "STUDENT",
    profile: null
}

export const profileSlice = createSlice({
  name: 'studentProfile',
  initialState: initialState,
  reducers: {
    setProfile: (state, action: PayloadAction<Profile>) => {
        return action.payload;
    }, 
    updatePrn: (state, action: PayloadAction<string>) => {
      if (state.profile) {
        state.profile.prn = action.payload;
      }
    }, 
    updatePhoneNumber: (state, action: PayloadAction<string | null>) => {
      if (state.profile) {
          state.profile.phoneNumber = action.payload;
      }
    }, 
    updateAbout: (state, action: PayloadAction<string | null>) => {
      if (state.profile) {
          state.profile.about = action.payload;
      }
    },
    updateResumeLink: (state, action: PayloadAction<string | null>) => {
      if (state.profile) {
          state.profile.resumeLink = action.payload;
      }
    },
    updateDateOfBirth: (state, action: PayloadAction<string | null>) => {
      if (state.profile) {
          state.profile.dateOfBirth = action.payload;
      }
    },
    updateGraduationYear: (state, action: PayloadAction<string | null>) => {
      if (state.profile) {
          state.profile.graduationYear = action.payload;
      }
    },
    updateCourse: (state, action: PayloadAction<string | null>) => {
      if (state.profile) {
          state.profile.course = action.payload;
      }
    },
    updateBranch: (state, action: PayloadAction<string | null>) => {
      if (state.profile) {
          state.profile.branch = action.payload;
      }
    },
    updatePanel: (state, action: PayloadAction<string | null>) => {
      if (state.profile) {
          state.profile.panel = action.payload;
      }
    },
    updateGender: (state, action: PayloadAction<string | null>) => {
      if (state.profile) {
          state.profile.gender = action.payload;
      }
    },
    updateSkills: (state, action: PayloadAction<Skill[]>) => {
      if (state.profile) {
          state.profile.skills = action.payload;
      }
    },  
  updateProjects: (state, action: PayloadAction<Project[]>) => {
      if (state.profile) {
          state.profile.projects = action.payload;
      }
    },  
    updateCertificates: (state, action: PayloadAction<Certificate[]>) => {
      if (state.profile) {
          state.profile.certificates = action.payload;
      }
    },  
    updateSocials: (state, action: PayloadAction<StudentSocialLinks[]>) => {
      if (state.profile) {
          state.profile.socials = action.payload;
      }
    },
  }
})

export const { 
  setProfile, 
  updatePrn, 
  updatePhoneNumber,
  updateAbout, 
  updateResumeLink, 
  updateDateOfBirth, 
  updateGraduationYear, 
  updateCourse, 
  updateBranch, 
  updatePanel, 
  updateGender, 
  updateSkills, 
  updateProjects, 
  updateCertificates, 
  updateSocials } = profileSlice.actions

export const selectProfile = (state: RootState) => state.profile;

export const selectFirstLetterOfEmail = (state: RootState) => {
    return state.profile.email.charAt(0).toUpperCase();
};

export default profileSlice.reducer