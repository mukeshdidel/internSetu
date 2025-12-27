import { callBackend } from "@/actions/backend-proxy"
import Button from "@/components/ui/Button"
import Card from "@/components/ui/Card"
import DropDownmenu from "@/components/ui/DropDownmenu"
import Input from "@/components/ui/Input"
import Tag from "@/components/ui/Tag"
import { SocialMediaPlatform, StudentSocialLinks, updateSocials } from "@/lib/features/profile/profileSlice"
import { useAppDispatch } from "@/lib/hooks"
import { Edit, ExternalLink, X } from "lucide-react"
import Link from "next/link"
import { useEffect, useState } from "react"

const Socials = ({socials}: {socials: StudentSocialLinks[]}) => {

    const dispatch = useAppDispatch();
    const [availableSocials, setAvailableSocials] = useState<SocialMediaPlatform[]>([]);

    const [selectedSocialPlatform, setSelectedSocialPlatform] = useState<SocialMediaPlatform | null>(null);
    const [link, setLink] = useState<string>("");
    const [edit, setEdit] = useState(false);



    const fetchAvailableSocials = async () => {
        try {
            const res = await callBackend("/public/social-media");
            if(!res.success) {
                throw new Error("Failed to fetch social media platforms");
            }        
            console.log(res.data);
            
            setAvailableSocials(res.data);
        }
        catch (error) {
            console.error("Error fetching social media platforms:", error);
        }
    }

    const handleAddSocial = async () => {
        if(!selectedSocialPlatform || !link) return;

        try {
            const res = await callBackend("/student/profile/social/"+ selectedSocialPlatform.id + "?link=" + link, "POST");
            if(!res.success) {
                throw new Error("Failed to add social link");
            }
            dispatch(updateSocials([...socials, res.data]));
            setSelectedSocialPlatform(null);
            setLink("");
        }
        catch (error) {
            console.error("Error adding social link:", error);
        }
    }

    useEffect(()=>{
        fetchAvailableSocials();
    }, [])

    const handleCancel = () => {
        setEdit(false);
    }

  return (
    <Card className="flex flex-col justify-between gap-4 p-4 md:p-8 border border-neutral-300 dark:border-neutral-600 overflow-visible">
        
        <div className="flex justify-between items-center mb-4">
            <h3 className="text-xs font-extrabold uppercase md:mb-6 ml-2">
                Skills
            </h3> 
            <Button variant="ghost" className="px-4" onClick={() => {
                if(edit) {
                    handleCancel();
                } else {
                    setEdit(true);
                }
            }}>
                {edit ? <X className="size-4" /> : <Edit className="size-4"/>}
            </Button>
        </div>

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
            {
                edit &&  <div className="flex gap-2">
                    <DropDownmenu 
                        optoins={availableSocials.filter(s => !socials.find(social => social.socialMediaPlatform.id === s.id)).map(s => ({label: s.name, value: s.id}))}
                        onSelect={(value)=> setSelectedSocialPlatform(availableSocials.find(s => s.id === value) || null)}
                        placeholder="+ Add Social"
                        isSearchable={true}
                        className="w-full bg-neutral-700"
                        listClassName="h-20"
                        selectedValue={null}
                    />
                    <Input value={link} onChange={(e) => setLink(e.target.value)} className="mt-0" placeholder="Profile Link..."  />
                    <Button onClick={()=>handleAddSocial}  className="px-4" >Add</Button>
                </div>
            }
        </div>
    </Card>
  )
}

export default Socials