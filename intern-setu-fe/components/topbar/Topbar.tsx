"use client"
import { Bell, Menu } from "lucide-react";
import Button from "../ui/Button";
import ProfileDropDown from "./ProfileDropDown";
import { useEffect, useRef, useState } from "react";


const Topbar = () => {

  const [profileDropDownOpen, setProfileDropDownOpen] =  useState(false);
  const profileDropDownRef = useRef<HTMLDivElement>(null);

  const [notifyDropDownOpen, setNotifyDropDownOpen] =  useState(false);
  const notifyDropDownRef = useRef<HTMLDivElement>(null);

  useEffect(()=>{
    const handleClickOutside = (event: MouseEvent) => {
      if (profileDropDownRef.current && !profileDropDownRef.current.contains(event.target as Node)) {
        setProfileDropDownOpen(false);
      }
    }
    document.addEventListener("mousedown", handleClickOutside);
    return () => {
      document.removeEventListener("mousedown", handleClickOutside);
    }
  }, [])

  useEffect(() => {
    const handleNotifyClickOutside = (event: MouseEvent) => {
      if (notifyDropDownRef.current && !notifyDropDownRef.current.contains(event.target as Node)) {
        setNotifyDropDownOpen(false);
      }
    }
    document.addEventListener("mousedown", handleNotifyClickOutside);
    return () => {
      document.removeEventListener("mousedown", handleNotifyClickOutside);
    }
  }, [])

  return (
    <div className="flex justify-between items-center px-2 lg:px-4 py-2 sticky top-0 bg-white dark:bg-black z-50 backdrop-blur-md">
      <div className="flex gap-2 items-center">
        <Button variant="ghost" 
          onClick={() => {}}
        >
          <Menu />
        </Button>
        <img src="/internSetuLogo2.png" alt="" className="h-6" />
      </div>
      <div className="flex items-center gap-4">
        <Button variant="ghost" onClick={()=>{}}>
         <Bell />
        </Button>
        <div className="relative">
          <div 
            className="bg-sky-700 text-white rounded-full w-8 h-8 flex items-center justify-center cursor-pointer"
            onClick={() => setProfileDropDownOpen(!profileDropDownOpen)}  
          >
            M
          </div>
          <ProfileDropDown profileDropDownOpen={profileDropDownOpen} profileDropDownRef={profileDropDownRef} />
        </div>
      </div>
    </div>
  );
};

export default Topbar;