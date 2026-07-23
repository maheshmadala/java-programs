class Student {

    String college;
    String name1, name2, name3, name4, name5;

    Student( String name1, String name2, String name3, String name4, String name5 )
       {
                    this(name1, name2, name3, name4);
                  this.name5 = name5;
    }

    Student( String name1, String name2, String name3, String name4 )
       {
                   this(name1, name2, name3);
                   this.name4 = name4;
    }

    Student( String name1, String name2, String name3 ) 
                {
                  this(name1, name2);
                    this.name3 = name3;
    }

    Student( String name1, String name2  ) 
{
               this(name1);
                    this.name2 = name2;
    }

    Student( String name1 )
    {
        this();
        this.name1 = name1;
    }

    Student()
{
        college = "Gist";
    }

    public static void main(String args[]){
        Student s = new Student("Ramesh", "Mahesh", "Avinash", "Rajesh", "Charan");
	
        System.out.println("College Name : " + s.college);
        System.out.println("Name1 : " + s.name1);
        System.out.println("Name2 : " + s.name2);
        System.out.println("Name3 : " + s.name3);
        System.out.println("Name4 : " + s.name4);
        System.out.println("Name5 : " + s.name5);
    }
}