import java.io.*;
import java.util.*;

class program588
{
    public static void main(String A[]) throws Exception
    {
        String str = "Hello";

        byte Arr[] = str.getBytes();

        byte Key = 0x11;

        System.out.println("Orignal Data : "+str);

        System.out.println("Length of Arr is : "+Arr.length);

        // Encryption process
        for(int i = 0;i < Arr.length;i++)
        {
            Arr[i] = (byte)(Arr[i] ^ Key);
        }

        String output = new String(Arr);

        System.out.println("Encrypted data : "+output);

        // Decription process
        for(int i = 0;i < Arr.length;i++)
        {
            Arr[i] = (byte)(Arr[i] ^ Key);
        }

        String out = new String(Arr);

        System.out.println("Decrypted Data : "+out);
    }
}