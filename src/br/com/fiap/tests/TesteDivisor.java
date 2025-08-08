package br.com.fiap.tests;

import br.com.fiap.models.Divisor;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TesteDivisor {
    public static void main (String[] args) {
        Scanner leitor = new Scanner(System.in);

        try {
            Divisor divisor = new Divisor();
            System.out.println("Digite o segundo número:");
            divisor.setNumero2(leitor.nextInt());

            divisor.calcular();

        } catch (ArithmeticException e) {
            System.out.println("Não é possível dividir por zero.");
        } catch (InputMismatchException e){
            System.out.println("Entrada inválido, favor digitar um número");
        } catch (RuntimeException e){
            System.out.println("Erro inesperado");
        }finally {
            System.out.println("Obrigada por usar nosso sistema!");
        }

    }
}
