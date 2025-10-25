/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package assessment1;
import java.util.*;
/**
 *
 * @author Elio
 */
public class Triangle {

    double s1, s2, s3;

   public Triangle() { 
        s1 = s2 = s3 = 1.0;
    }
   public Triangle(double side1,double side2,double side3){
       s1=side1;
       s2=side2;
       s3=side3;
   }
   public double Area(){
       double Area;
       double s= (s1+s2+s3)/2;
       Area= Math.sqrt(s*(s-s1)*(s-s2)*(s-s3));
       return Area;
   }
   public double Perimeter(){
       return s1+s2+s3;
   }
  public static void main(String[]args){
        Triangle tr1=new Triangle();
        Triangle tr2=new Triangle(4,5,6);
       System.out.println("Triangle 1:");
       System.out.println(tr1.Area());
       System.out.println(tr1.Perimeter());
       System.out.println("Triangle 2:");
       System.out.println(tr2.Area());
       System.out.println(tr2.Perimeter());
       
       
       
  }
    }
  