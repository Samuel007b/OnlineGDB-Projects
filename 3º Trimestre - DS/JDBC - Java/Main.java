/*
Programa principal para 
@author samuelmiranda
*/
public class Main
{
	public static void main(String[] args) {
		Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(“SELECT id, nome FROM Aluno”);
        while (rs.next()) {
            System.out.print(rs.getInt(1)+”:”);
            System.out.print(rs.getString(”nome”));
        }
	}
}
