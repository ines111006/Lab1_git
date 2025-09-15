package lab1;

public class Utentes {
String name;
String genero;
int idade;
float altura;
int peso;
public Utentes(String name, String genero, int idade, float altura, int peso) {
	super();
	this.name = name;
	this.genero = genero;
	this.idade = idade;
	this.altura = altura;
	this.peso = peso;
	
}
public int getIdade() {
	return idade;
}
public void setIdade(int idade) {
	this.idade = idade;
}
public float getAltura() {
	return altura;
}
public void setAltura(float altura) {
	this.altura = altura;
}
public int getPeso() {
	return peso;
}
public void setPeso(int peso) {
	this.peso = peso;
}
public String getName() {
	return name;
}
public String getGenero() {
	return genero;
}
@Override
public String toString() {
	return "Utentes [name=" + name + ", genero=" + genero + ", idade=" + idade + ", altura=" + altura + ", peso=" + peso
			+ "]";
}
public float imcMassaCorporal(int peso,float altura) {
	float imc = peso/(altura*altura);
	return imc;
	
	
}
}
