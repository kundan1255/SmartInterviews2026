import java.io.OutputStreamWriter;
import java.util.Arrays;
import java.util.OptionalInt;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;

public class MaxElement {
  public static void main(String[] args) throws IOException {

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

    int numOfElements = Integer.parseInt(br.readLine());

    int arr[] = Arrays.stream(br.readLine().trim().split("\\s")).mapToInt(Integer::parseInt).toArray();

    int max = arr[0];

    for (int i = 0; i < arr.length; i++) {
      if (arr[i] > max) {
        max = arr[i];
      }
    }

    
   // System.out.print(max);

    OptionalInt max2 = Arrays.stream(arr).max();

   int max4= max2.getAsInt();

   System.out.print(max4);


  }
}