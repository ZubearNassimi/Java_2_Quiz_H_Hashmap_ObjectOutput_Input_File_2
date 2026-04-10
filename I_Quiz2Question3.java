package Quiz2Questions.H_Hashmap_ObjectOutput_Input_File;

/*
Read out a HashMap from an object file.

Country    Name         Population   Gdp
-----------------------------------------
india     "India "      1000000000  5.25
argentina "Argentina"   50000000    6.30
congo     "Congo "      60000000    8.30
*/

import java.io.*;
import java.util.*;

public class I_Quiz2Question3
{
    public static void main(String[] args) throws IOException, ClassNotFoundException, ClassCastException
    {
        File                md          = new File("countries.obj");
        FileInputStream     stream      = new FileInputStream(md);
        ObjectInputStream   input       = new ObjectInputStream(stream);
        
        HashMap             countries   = new HashMap();

        countries = (HashMap)input.readObject();

        for(Object object: countries.keySet()) //forloop only has access to objects
        {
            String key      = (String)object;
            Country value   = (Country)countries.get(key);
            System.out.println(key + ": " + value.population + " (" + value.gdp + ")");
        }

        input.close();
        stream.close();
    }
}

/*
//Not needed since already in output file

class Country implements Serializable
{
    String  name;
    int     population;
    double  gdp;

    public Country(String name, int population, double gdp)
    {
        this.name       = name;
        this.population = population;
        this.gdp        = gdp;
    }
}
*/
