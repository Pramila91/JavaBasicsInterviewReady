package stringPrograms;

public class StringBasics {
    public static void main(String[] args){

        String name="Pramila";
        System.out.println("Hello to World of!"+name);
       //String Function IndexOf
        System.out.println("This is index of a i.e first occurrence of a :"+name.indexOf('a'));

        //ConcatString
        String lastName="Lamba";
        String fullName=name+" "+lastName;
        System.out.println("Concat two Sting name with last name: "+name.concat(lastName));

        System.out.println("convert to lowercase my fullName: " + fullName.toLowerCase());
        System.out.println("Convert to upper case my name"+fullName.toUpperCase());

      //String methods
        String myName1="Pramila Lamba";
        System.out.println("My name is: "+myName1.substring(0, 7));
        System.out.println("My name is: "+myName1.substring(8, 13));
        System.out.println("My name is: "+myName1.substring(8, 13).toLowerCase());
        System.out.println("My name is: "+myName1.substring(8, 13).toUpperCase());
        System.out.println("My name is: "+myName1.substring(8, 13).length());
        System.out.println("My name is: "+myName1.substring(8, 13).charAt(0));
   ;
        System.out.println("My name is: "+myName1.substring(8, 13).charAt(2));
     //String Equal,NotEqual, == ,ignoreequal methods
     //1.String equals
     String s1="Hello";
     String s2="Hello";
     String s3="hello";
     String s4="Hello";

        System.out.println(s1.equals(s2));//output will be  true
        System.out.println(s1.equals(s3));// output will be
        System.out.println((s1==s4));//output will be
        System.out.println(s1.equalsIgnoreCase(s3));
        System.out.println(s1.equalsIgnoreCase(s4));
        System.out.println(s1==s2);
        System.out.println(s1.endsWith("o"));
        System.out.println(s1.startsWith("H"));
        System.out.println(s1.startsWith("e",1));
        System.out.println(s1.compareTo(s2));
        System.out.println(s1.compareTo(s3));
        System.out.println(s3.compareTo(s1));
        System.out.println(s1.compareToIgnoreCase(s3));
        System.out.println(s1.contains("l"));
        System.out.println(s1.contains("o"));
        System.out.println(s1.contains("H"));
        System.out.println(s1.contains("e"));
        System.out.println(s1.contains("llo"));
        System.out.println(s1.contains("ll"));






    }
}

