/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Prova;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Random;
import java.util.Scanner;


    public class Prova1 {
    
        
  //   Atividade 1

//    public static void main(String[] args) {
//    
//    Scanner teclado = new Scanner (System.in);
//    int opcao = 0;
//    int progresso = 0;
//    System.out.println("Fuga da floresta: ");
//    System.out.println("Voce se depara com um gerador de energia quebrado, porem escuta passos por perto, o que voce faz?");
//    boolean fuga = false;
//    
//    
//    do{
//    
//        System.out.println("1. Fazer gerador (25%) ");
//        System.out.println("2. Esconder-se no armario (pausa)");
//        System.out.println("3. Fugir para a floresta (desistir)");
//        opcao = teclado.nextInt();
//        
//        switch(opcao){
//            case 1:
//                progresso += 25;
//                System.out.println("Voce fez 25% do gerador, progresso atual: "+progresso+"%");                
//                break;
//            case 2:
//                System.out.println("Voce se escondeu");
//                break;
//            case 3:
//                System.out.println("Voce desistiu");
//                fuga = false;
//        }
//        
//    if(progresso == 100){
//        System.out.println("voce venceu!");
//        fuga = true;
//    }    
//        
//    }while(fuga != true && opcao != 3);
//       
//    
//    }
//}
        
   // Atividade 2 // incompleta
        
//        public static void gargalo(int cpu, int gpu){
//        
//        int dif = 15;
//            
//        }
//        
//        public static void main(String[] args) {
//        Scanner teclado = new Scanner (System.in);
//            
//        System.out.println("Digite a nota para sua CPU (1 a 100): ");
//          int cpu = teclado.nextInt();
//          
//        System.out.println("Digite a nota para a sua GPU (1 a 100):");
//          int gpu = teclado.nextInt();
//            
//            
//            
//            
//          
//        }
//    }


    // Atividade 3
        
//        public static void main(String[] args) {
//        Scanner teclado = new Scanner (System.in);
//        int bateriatotal = 100;    
//            
//            
//        System.out.println("Voce esta caminhando em um corredor escuro com sua lanterna:");
//        
//        while(bateriatotal > 0){
//            
//            System.out.println("Bateria atual: "+bateriatotal+"%");
//            System.out.println("Qual sua decisao?");
//            System.out.println("1. caminhar");
//            System.out.println("2. recarregar a lanterna");
//            int escolha = teclado.nextInt();
//            
//            if(escolha == 1){
//                System.out.println("-20% de bateria");
//                bateriatotal -= 20;
//            }else if (escolha == 2){
//                System.out.println("voce recarregou 40%");
//                bateriatotal += 40;
//            }else{
//                System.out.println("Escolha uma opcao valida");
//                System.out.println("Voce perdeu 5% de bateria");
//               bateriatotal -= 5;
//            }
//            
//            if(bateriatotal > 100){
//                System.out.println("Voce nao pode recarregar mais que 100%");
//                bateriatotal = 100;
//            }
//            
//        }    
//        
//            System.out.println("Ops, voce ficou sem bateria");
//        
//        }
//    }
        

    // Atividade 4
        
//        public static void main(String[] args) {
//        Scanner teclado = new Scanner (System.in);
//        
//        HashSet<String> jogos = new HashSet<>();
//        int opcao;
//        boolean temjogo = false;
//            jogos.add("gta-vi");
//            jogos.add("pragmata");
//            jogos.add("windrose");
//         
//            System.out.println("Menu de indicacao para o GOTY 2026");
//        
//        do{
//            
//            System.out.println("1. Indique um jogo");
//            System.out.println("2. Ver lista");
//            System.out.println("0. Encerrar");
//            opcao = teclado.nextInt();
//            
//            if(opcao == 1){
//                System.out.println("Digite o jogo para indicar:");
//                String jogo = teclado.next();
//              
//            if(jogos.contains(jogo)){
//                System.out.println("ops, esse jogo ja foi indicado.");
//            }else{
//                jogos.add(jogo);
//                System.out.println("Jogo indicado com sucesso");
//            }    
//                
//                
//            } else if(opcao == 2){
//                for(String jogo : jogos){
//                    System.out.println(jogo);
//                }
//            }
//            
//        }while(opcao != 0);
//         System.out.println("Voce escolheu sair");
//        
//            
//        }
//    }
        

   // Atividade 5
        
//    public static void main(String[] args) {
//    Scanner teclado = new Scanner (System.in);
//        
//     String[][] matriz = new String[3][3];  
//     
//     System.out.println("Digite 3 filmes para ser indicado, o genero dos 3 filmes e a nota(1 a 5):");
//     for (int i = 0; i < 3; i++) {
//         for (int j = 0; j < 3; j++) {
//         System.out.println("Elemento ["+i+"]["+j+"] : ");
//         
//         matriz[i][j] = teclado.next();
//             
//         }
//         }
//     
//     for (int i = 0; i < matriz.length; i++) {
//                for (int j = 0; j < 3; j++) {
//                    System.out.print(matriz[j][i]+" ");
//                    
//                }
//                
//                System.out.println();
//     }
//        }
//    
//    }

  // Atividade 6
        
//        public static void lista (ArrayList<String> animes){
//            
//        for(String listaanime: animes){
//        System.out.println(listaanime);
//        }
//         
//        }
//        
//        public static void main(String[] args) {
//        String escolha = " ";   
//        ArrayList<String> animes = new ArrayList<>();    
//        Scanner teclado = new Scanner (System.in);
//        
//        System.out.println("Lista de animes assistidos!");
//       
//        while(!escolha.equalsIgnoreCase("sair")){
//        System.out.println("Digite o anime: ");  
//        System.out.println();  
//        animes.add(teclado.nextLine());
//        System.out.println("Digite sair para encerrar(ou 'enter' para continuar):");   
//        escolha = teclado.nextLine();
//        
//           
//        }
//            System.out.println("voce escolheu sair");
//            System.out.println("Lista atualizada:");
//            lista(animes);
//        
//        
//        }
//    }
        

  // Atividade 7 // incompleta
        
//        public static void main(String[] args) {
//            
//         Scanner teclado = new Scanner (System.in);   
//         String [] inventario = {"espada","pocao","machado","picareta"};
//         ArrayList<String> bau = new ArrayList<>();  
//         
//         bau.add("1.prata");
//         bau.add("2.espada");
//         bau.add("3.ferro");
//         bau.add("4.pedra");
//         bau.add("5.ataduras");
//         bau.add("6.machado");
//         bau.add("7.vara de pesca");
//         bau.add("8.pocao");
//         bau.add("9.picareta");
//         bau.add("10.ouro");
//         
//         System.out.println("Voce e um heroi que possui um bau acoplado ao seu personagem");
//         
//         System.out.println("inventario pessoal:");
//         for (int i = 0; i < inventario.length; i++) {
//            System.out.println("Numero "+(i+1)+" : "+inventario[i]);
//        }
//         
//         System.out.println("\ninventario do bau:");
//           for(String itens : bau){
//         System.out.println(itens);
//       }      
//         
//           do{
//               
//               System.out.println("Escolha um item do bau para equipar no personagem: ");
//               int opcao = teclado.nextInt();
//               
//               switch(opcao){
//               
//               case 1:
//               System.out.println("Prata foi adicionado ao inventario");
//               bau.remove("prata");
//               inventario.add("prata");
//               break;
//           case 2:
//                System.out.println("espada nao foi adicionado ao inventario");
//                break;
//           case 3:
//                System.out.println("Arquivo salvo como copia");
//               break;
//           case 4:
//               System.out.println("Voce escolheu sair sem salvar");
//               break;
//           case 5:
//                System.out.println("Voce escolheu sair");
//               break;
//           
//               default:
//                   System.out.println("Opcao invalida");
//                   break;
//           }
//            
//       }while();
//        
//           }
        

   // Atividade 8
      
        HashSet<String> vips = new HashSet<>(); 
        
        public static void cpfs(String cpf) {
        HashSet<String> vips = new HashSet<>(); 
        
        vips.add("24354387690");
        vips.add("09854178043");
        vips.add("68497134756");
            
        for (String a : vips) {
            System.out.println(a);
        
        }
        }
        
        
        public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        HashSet<String> vips = new HashSet<>(); 
        boolean vip = false;
        
        System.out.println("Digite o seu cpf:");  
        String cpf = teclado.next();    
        
        if(vips.contains(cpf)){
            vip = true;
            
            System.out.println("CPF encontrado, voce e vip");
            vips.add(cpf);
        }else{
            
            vip = false;
            System.out.println("CPF nao encontrado, voce nao e vip");
            
        }
            
        cpfs(cpf);
        
        }
        
    }


    
