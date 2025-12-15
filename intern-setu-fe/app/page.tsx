"use client"
import DropDownmenu from "@/components/ui/DropDownmenu"
import Input from "@/components/ui/Input"

const page = () => {
  return (
    <div className="flex-1">
      <DropDownmenu
        optoins={[
          {label: "Internship", value: "internship"},
          {label: "Full-time", value: "fulltime"},
          {label: "Part-time", value: "parttime"},
        ]}
        onSelect={(value) => console.log(value)}
        selectedValue=""
        placeholder="Select Job Type"
        className=""
        isSearchable={true} 
      />
    </div>
  )
}

export default page