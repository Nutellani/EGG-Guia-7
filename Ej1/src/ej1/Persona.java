package ej1;

public class Persona {
    
    private String name;
    private Integer DNI;
    private Integer age;

    public Persona() {
    }
    
    public Persona(String name, Integer DNI, Integer age){
        this.name = name;
        this.DNI = DNI;
        this.age = age;
    }

    
    
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getDNI() {
        return DNI;
    }

    public void setDNI(Integer DNI) {
        this.DNI = DNI;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    @Override
    public String toString(){
        return "Nombre: " + name + ", ";
    }
    
}
