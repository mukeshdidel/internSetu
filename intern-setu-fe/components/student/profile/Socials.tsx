import { callBackend } from "@/actions/backend-proxy"
import Card from "@/components/ui/Card"
import DropDownmenu from "@/components/ui/DropDownmenu"
import Input from "@/components/ui/Input"
import Tag from "@/components/ui/Tag"
import { SocialMediaPlatform, StudentSocialLinks, updateSocials } from "@/lib/features/profile/profileSlice"
import { useAppDispatch } from "@/lib/hooks"
import { ExternalLink } from "lucide-react"
import Link from "next/link"
import { useEffect, useState } from "react"

const Socials = ({socials, edit}: {socials: StudentSocialLinks[], edit: boolean}) => {

    const dispatch = useAppDispatch();
    const [availableSocials, setAvailableSocials] = useState<SocialMediaPlatform[]>([]);

    const fetchAvailableSocials = async () => {
        try {
            const res = await callBackend("/public/social-media");
            if(!res.success) {
                throw new Error("Failed to fetch social media platforms");
            }        
            setAvailableSocials(res.data);
        }
        catch (error) {
            console.error("Error fetching social media platforms:", error);
        }
    }

    useEffect(()=>{
        fetchAvailableSocials();
    }, [])

  return (
    <Card className="flex flex-col justify-between gap-4 p-4 md:p-8 border border-neutral-300 dark:border-neutral-600 overflow-visible">
        <h3 className="text-xs font-extrabold uppercase mb-4">
            Network
        </h3>
        <div className="flex flex-wrap gap-3">
            {socials.map((social) => (
             edit ? 
                <Link
                    key={social.id}
                    href={social.link}
                    target="_blank"
                >
                    <Tag className="flex gap-2" >
                        <p>{social.socialMediaPlatform.name}</p>
                        <ExternalLink className="w-4 h-4 ml-1" />
                    </Tag>
                </Link>
            :
                <Tag className="hover-" onClick={()=>dispatch(updateSocials(socials.filter(s => s.id !== social.id)))}>
                    <p>{social.socialMediaPlatform.name}</p>
                </Tag>
            ))}
            {/* {
                edit &&  <div className="flex gap-2">
                    <DropDownmenu 
                        optoins={availableSocials.filter(s => !socials.find(social => social.socialMediaPlatform.id === s.id)).map(s => ({label: s.name, value: s.id}))}
                        onSelect={(value)=>{}}
                        placeholder="+ Add Social"
                        isSearchable={true}
                        className="w-full bg-neutral-700"
                        listClassName="h-20"
                        selectedValue={null}
                    />
                    <Input value="" onChange={()=>{}} label="Link" />
                </div>
            } */}
        </div>
    </Card>
  )
}

export default Socials