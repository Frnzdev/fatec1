package org.example;

/**
 * Hello world!

 */
public class App 
{
    public static void main( String[] args )
    {
        Empregado emp1 = new Empregado();
        emp1.setIdade(18);
        System.out.println(emp1.getIdade());
        emp1.aumentarIdade(21);
        System.out.println(emp1.getIdade());

    }
}
