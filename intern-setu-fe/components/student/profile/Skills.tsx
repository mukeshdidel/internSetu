"use client"
import Card from "@/components/ui/Card"
import DropDownmenu from "@/components/ui/DropDownmenu"
import Tag from "@/components/ui/Tag"
import { Skill, updateSkills } from "@/lib/features/profile/profileSlice"
import { useAppDispatch } from "@/lib/hooks"
import { useState } from "react"

const Skills = ({skills, edit}: {skills: Skill[], edit: boolean}) => {
    const dispatch = useAppDispatch();

    const [error , setError] = useState("");
    const [isError, setIsError] = useState(false);
    
    const availableSkills = [
        {label: "JavaScript", value: 1},
        {label: "TypeScript", value: 2},
        {label: "React", value: 3},
        {label: "Node.js", value: 4},
        {label: "Python", value: 5},
        {label: "Django", value: 6},
        {label: "Java", value: 7},
    ];

  return (
    <Card className="flex flex-col  justify-between gap-4 p-4 md:p-8 border border-neutral-300 dark:border-neutral-600 overflow-visible">
        <h3 className="text-xs font-extrabold uppercase mb-4">
            Competencies
        </h3> 

        <div className="flex flex-wrap gap-2">
            {
                skills.map((skill) => (
                    <Tag
                    key={skill.id}
                    onClick={()=>{dispatch(updateSkills(skills.filter((s) => s.id !== skill.id)))}}
                    className={`${edit ? "cursor-pointer hover:bg-red-500 text-white" : ""}`}
                >
                    {skill.name}
                    </Tag>
                ))
            }
            {
                edit && 
                <DropDownmenu
                    optoins={availableSkills.filter((option) => !skills.find((skill) => skill.id === option.value))}
                    onSelect={(value)=> dispatch(updateSkills([...skills, {id: value as number, name: availableSkills.find((skill) => skill.value === value)?.label || ""}]))}
                    placeholder="+ Add Skill"
                    isSearchable={true}
                    className="w-full bg-neutral-700"
                    listClassName="h-20"
                    error={error}
                    isError={isError}
                    selectedValue={null} 
                />
            }
        </div>
    </Card>
    )  
}

export default Skills