package Systemdesignnew.LLD.PATTERNS.Builder;

public class User {
 private String name;
 private int rollNum;
 private String place;
 private int age;
 public String getName() {
     return this.name;
 }
 public int getRollNum() {
     return this.rollNum;
 }
 public String getPlace() {
     return this.place;
 }
 public int getAge() {
     return this.age;
 }
    public User(Builder b){
        this.name=b.name;
        this.rollNum=b.rollNum;
        this.place=b.place;
        this.age=b.age;
    }  
    public  static class Builder{
       private String name;
      private  int rollNum;
      private  String place;
       private int age;
        public  Builder(String name,int rollNum){
            this.name=name;
            this.rollNum=rollNum;
        } 
        public Builder place(String place){
            this.place=place;
            return this;
        }
        public Builder age(int age){
            this.age=age;
            return this;
        }
        public User build(){
            return new User(this);
        }
    } 
}
