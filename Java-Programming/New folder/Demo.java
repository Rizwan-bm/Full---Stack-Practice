package Com.java;

import java.util.Scanner;

public class Demo {
public static void main(String[] args) {
Scanner input = new Scanner(System.in);
array(input);
}

public static void array(Scanner input) {
int[] arr = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 10};
for (int k = 0; k < arr.length; k++) {
if (arr[k] % 2 == 0) {
System.out.println(arr[k]);
}
}

System.out.println(arr[3]);

int[] array = new int[5];
for (int i = 0; i < array.length; i++) {
array[i] = input.nextInt();
}
for (int i = 0; i < array.length; i++) {
System.out.println(array[i]);
}
}
}
