class Doctor {

public static void treatment(String patientName,String disease,int age)
{
System.out.println("treatment started");

Nurse.assist(patientName);

System.out.println(patientName+" you were cured from "+disease);





System.out.println("treatment ended");



}
}