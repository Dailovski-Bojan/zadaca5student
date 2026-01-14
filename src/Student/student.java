package Student;
/*kreiraj klasa student koj ima dva konstruktori, eden e so dva parametri student(int i, string n)
 * a drugiot e so 3 parametri strudent(int i,string n, int a). Podatocite se identifikacisti broj, 
 * ime i starost na studentot
 */
public class student {
int id ; // data member(instancirana varijabla)
String ime; //data member -||-
int starost ; //data member -||-

student(int i, String n) { //konstruktor so 2 parametri
	id= i;
	ime = n;
}
student(int i, String n, int a){//konstruktor so 3 parametri overloading
	id = i;
	ime = n;
	starost = a;
}
void display() { //metod
System.out.println(id+" "+ime+ " "+starost);
}
public static void main(String args []) {
	student s1 = new student(111,"Petar"); //kreiraj objekt s1
	student s2 = new student(222, "Marko", 25); // kreiraj objekt s2
	s1.display(); //pecati - s1
	s2.display(); //pecati - s2
}
}