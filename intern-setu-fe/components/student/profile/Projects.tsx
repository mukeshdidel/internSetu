import Card from '@/components/ui/Card'
import { Project } from '@/lib/features/profile/profileSlice'
import { Award, Folder } from 'lucide-react'

const Projects = ({ projects }: {projects: Project[]}) => {
  return (
    <Card className="p-4 md:p-8 border border-neutral-300 dark:border-neutral-600">
        <h3 className="text-xl font-bold flex items-center gap-3 mb-6 dark:text-white">
            Projects
        </h3>

        <div className="grid grid-cols-1 md:grid-cols-2 xl:grid-cols-3 gap-6">
            {projects.map((project) => (
            <Card
                key={project.id}
                className="p-6 bg-neutral-300 border-neutral-200 dark:bg-neutral-700 dark:border-neutral-600" 
            >
                <div className="flex items-center gap-4">
                    <h4 className="font-bold text-lg mb-2 ">
                        {project.name}
                    </h4>
                    <p className="text-sm text-gray-500 dark:text-gray-400">
                        {project.description}
                    </p>
                </div>
            </Card>
            ))}
        </div>
    </Card>
  )
}

export default Projects