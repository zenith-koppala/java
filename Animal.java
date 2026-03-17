 class Animall {
  void eats(){
    System.out.println("eating");
  }
}
class Dog extends Animall{
    void barks(){
        System.out.println("barking");
    }
}
class Aniaml{
    public static void main(String args[]){
        Dog d=new Dog();
        d.barks();
        d.eats();
    }
}
