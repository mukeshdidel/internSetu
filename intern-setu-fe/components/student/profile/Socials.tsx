import Card from "@/components/ui/Card"
import Tag from "@/components/ui/Tag"
import { StudentSocialLinks } from "@/lib/features/profile/profileSlice"
import { ExternalLink, Globe } from "lucide-react"
import Link from "next/link"

const Socials = ({socials, edit}: {socials: StudentSocialLinks[], edit: boolean}) => {
  return (
    <Card className="flex flex-col justify-between gap-4 p-4 md:p-8 border border-neutral-300 dark:border-neutral-600">
        <h3 className="text-xs font-extrabold uppercase mb-4">
            Network
        </h3>

        <div className="flex flex-wrap gap-3">
            {socials.map((social) => (
            <Link
                key={social.id}
                href={social.link}
                target="_blank"
            >
                <Tag className="flex gap-2">
                    <p>{social.socialMediaPlatform.name}</p>
                    <ExternalLink className="w-4 h-4 ml-1" />
                </Tag>
            </Link>
            ))}
        </div>
    </Card>
  )
}

export default Socials