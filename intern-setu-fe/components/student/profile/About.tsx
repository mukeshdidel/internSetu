import Card from "@/components/ui/Card"
import Input from "@/components/ui/Input"
import { updateAbout } from "@/lib/features/profile/profileSlice";
import { useAppDispatch } from "@/lib/hooks";

const About = ({ about, edit }: { about: string | null, edit: boolean }) => {


  const dispatch = useAppDispatch();

  return (
    <Card className="p-4 md:p-8 border border-neutral-300 dark:border-neutral-600">
        <h3 className="text-xl font-extrabold mb-4 ">
            Professional Summary
        </h3>
        {
          edit ? 
            <Input value={about || ""} onChange={(e)=>dispatch(updateAbout(e.target.value))} label="about" className="mb-4" /> 
            :  
            <p className="text-gray-600 dark:text-gray-400 text-lg max-w-5xl">
              {about || "Write a short, powerful summary highlighting your skills, goals, and interests."}
            </p>
        }

    </Card>
  )
}

export default About

