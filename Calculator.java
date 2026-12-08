import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
public class Main {
	public static void main(String[] args) {
		Scanner sc=null;
		try{
		File file=new File("input.txt");
		sc=new Scanner(file);
		} catch(FileNotFoundException e){
			System.out.println("Файл не найден");
			return;
		}
			String input=sc.nextLine();
			String[] parts=input.split(" ");
			try{
				double operand1=Double.parseDouble(parts[0]);
				double operand2=Double.parseDouble(parts[2]);
				if(!parts[1].equals("+")&&!parts[1].equals("-")&&!parts[1].equals("*")&&!parts[1].equals("/")){
					throw new IllegalArgumentException("Неверная операция");
				}
				if(parts[1].contains("/")&&operand2==0){
					throw new ArithmeticException();
				}
				switch(parts[1]){
					case "+":
						System.out.println(operand1+operand2);
						System.out.println();
						break;
						
					case "-":
						System.out.println(operand1-operand2);
						System.out.println();
						break;
						
					case "*":
						System.out.println(operand1*operand2);
						System.out.println();
						break;
						
					case "/":
						System.out.println(operand1/operand2);
						System.out.println();
				}
				
			} catch(NumberFormatException e){
				System.out.println("Error! Not number");
			} catch(IllegalArgumentException e){
				System.out.println("Operation Error!");
			} catch(ArithmeticException e){
				System.out.println("Error! Division by zero");
			}
		
	}
}