import StudentRegisterForm from "@/components/StudnetRegisterForm";
import Card from "@/components/ui/Card"
import axiosApi from "@/config/axiosConfig"


const page = async () => {
  
  let colleges = [];

  try {
    const res =  await axiosApi.get("/public/college");
    colleges = res.data;
  }
  catch (error) {
    return <div className="flex-1 flex justify-center items-center ">
      Error fetching data
      </div>
  }

  return (
    <div className="flex-1 flex justify-center items-center ">
        <Card className="p-6 lg:p-10">
          <h1 className="font-bold text-xl lg:text-2xl pt-4 pb-2">Welcome to InternSetu</h1>
          <p className="text-gray-500 ">Please register as a student to continue</p>
          <StudentRegisterForm colleges={colleges.map((college: any) => ({ label: college.name, value: college.id }))} />
        </Card>
    </div>
  )
}

export default page