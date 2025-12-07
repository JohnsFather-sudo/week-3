public class typecasting
{
    public static void main(String[] args)
    {
        //Primitive Type-casting
        byte b = 127;
        short c = b;// it automatically converts small to big. I.e byte to short with no data loss. THis is also widdening 
        double d = 127.67677;
        //float e = d; cant do this directly cause were making it go from big to small.
        float e = (float) d;//we have to write what data type were converting when going from big to small. Data loss is expected
        
        
    }
}