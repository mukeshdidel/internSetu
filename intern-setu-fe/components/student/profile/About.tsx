import Card from "@/components/ui/Card"

const About = ({ about }: { about: string | null }) => {
  return (
    <Card className="p-4 md:p-8 border border-neutral-300 dark:border-neutral-600">
        <h3 className="text-xl font-extrabold mb-4 ">
            Professional Summary
        </h3>
        <p className="text-gray-600 dark:text-gray-400 text-lg max-w-5xl">
            {about ||
            "Write a short, powerful summary highlighting your skills, goals, and interests."}
        </p>
    </Card>
  )
}

export default About