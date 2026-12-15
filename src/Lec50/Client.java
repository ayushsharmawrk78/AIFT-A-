package Lec50;

public class Client {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
Graph g = new Graph(7)
;


g.addedge(1, 2, 2);
g.addedge(1, 3, 7);
g.addedge(2, 4, 4);
g.addedge(2, 5, 1);
g.addedge(1, 4, 3);
g.addedge(5, 6, 7);
g.addedge(5, 7, 3);

System.out.println(g.hasedge(5, 7));
g.removeedge(1, 2);
g.Display();
	}

}
