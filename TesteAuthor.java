public class TesteAuthor{
	
	public static void main (String [] args){
		
		Author author = new Author (String name, String email, char gender);
		
		System.out.println ("Teste construtor: " + author.toString());
		
		System.out.println ("Nome:" + author.getName.toString());
		System.out.println ("Email: " + author.getEmail.toString());
		System.out.println ("Genero: " + author.getGender.toString());
		
		author.setEmail("MatuiiF1skunk@pocotom.com.br")
		System.out.println ("Teste Set: " + author.setEmail.toString());
		
	}
}