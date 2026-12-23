import java.io.*;
import java.util.*;

class program587
{
    public static void main(String A[]) throws Exception
    {
        String str = "Hello";

        byte Arr[] = str.getBytes();

        byte Key = 0x11;

        System.out.println("Orignal Data : "+str);

        System.out.println("Length of Arr is : "+Arr.length);

        for(int i = 0;i < Arr.length;i++)
        {
            Arr[i] = (byte)(Arr[i] ^ Key);
        }

        String output = new String(Arr);

        System.out.println("Encrypted data : "+output);
    }
}