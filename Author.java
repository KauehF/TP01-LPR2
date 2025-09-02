

public class Author
{
	private String name;
	private String email;
	private char gender;
	
	public Author(String name, String email, char gender)
	{
		this.name = name;
		this.email = email;
		if(this.gender == 'M' || this.gender == 'N')
		{
			this.gender = gender;
		}
		else
		{
			System.out.println"Isso não é um gênero, digite M para masculino e F para feminino";  
			throw new IllegalArgumentException("Gênero inválido.");			
		}		
	}
	
	public String getName(String name)
	{
		return this.name;
	}
	
	public String getEmail(String email)
	{
		return this.email;
	}
	
	public void setEmail(String email)
	{
		this.email = email;
	}
	
	public char getGender(char gender)
	{

	}
	
	public toString()
	{
		String retorno = "name= "getName ", email= " getEmail ", gender= " getGender;
		
		return retorno;
	}
}