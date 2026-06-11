public class ArvoreMain {
    public static void main(String[] args) {
        ArvoreNaria arvore = new ArvoreNaria();

        NoArvoreNaria ifc = new NoArvoreNaria("IFC");
        arvore.defineRaiz(ifc);

        NoArvoreNaria campusBlumenau = new NoArvoreNaria("Campus Blumenau");
        NoArvoreNaria campusCamboriu = new NoArvoreNaria("Campus Camboriu");
        NoArvoreNaria campusAraquari = new NoArvoreNaria("Campus Araquari");

        arvore.insereFilho(ifc, campusBlumenau);
        arvore.insereFilho(ifc, campusCamboriu);
        arvore.insereFilho(ifc, campusAraquari);

        NoArvoreNaria bcc = new NoArvoreNaria("BCC");
        NoArvoreNaria pedagogia = new NoArvoreNaria("Pedagogia");
        arvore.insereFilho(campusBlumenau, bcc);
        arvore.insereFilho(campusBlumenau, pedagogia);

        NoArvoreNaria ed1 = new NoArvoreNaria("Estruturas de Dados I");
        NoArvoreNaria prog2 = new NoArvoreNaria("Programacao II");
        NoArvoreNaria bd = new NoArvoreNaria("Banco de Dados");
        arvore.insereFilho(bcc, ed1);
        arvore.insereFilho(bcc, prog2);
        arvore.insereFilho(bcc, bd);

        NoArvoreNaria coord = new NoArvoreNaria("Coordenacao de Ensino");
        NoArvoreNaria biblioteca = new NoArvoreNaria("Biblioteca");
        arvore.insereFilho(campusCamboriu, coord);
        arvore.insereFilho(campusCamboriu, biblioteca);

        NoArvoreNaria adm = new NoArvoreNaria("admin.");
        arvore.insereFilho(campusAraquari, adm);

        System.out.println("Arvore IFC:");
        System.out.println(arvore.toString());

        System.out.println("vazio? " + arvore.vazia());
        System.out.println("Numero de nos: " + arvore.numNos());
        System.out.println("Numero de folhas: " + arvore.folhas());
        System.out.println("Altura: " + arvore.altura(ifc));

        System.out.println("Pertence 'Biblioteca'? " + arvore.pertence(ifc, "Biblioteca"));
        System.out.println("Pertence 'Direito'? " + arvore.pertence(ifc, "Direito"));
        System.out.println("Pertence 'BCC'? " + arvore.pertence(ifc, "BCC"));

        ArvoreNaria arvore2 = new ArvoreNaria();

        NoArvoreNaria ifc2 = new NoArvoreNaria("IFC");
        arvore2.defineRaiz(ifc2);

        NoArvoreNaria cBlumenau2 = new NoArvoreNaria("Campus Blumenau");
        NoArvoreNaria cCamboriu2 = new NoArvoreNaria("Campus Camboriu");
        NoArvoreNaria cAraquari2 = new NoArvoreNaria("Campus Araquari");

        arvore2.insereFilho(ifc2, cBlumenau2);
        arvore2.insereFilho(ifc2, cCamboriu2);
        arvore2.insereFilho(ifc2, cAraquari2);

        NoArvoreNaria bcc2 = new NoArvoreNaria("BCC");
        NoArvoreNaria pedagogia2 = new NoArvoreNaria("Pedagogia");
        arvore2.insereFilho(cBlumenau2, bcc2);
        arvore2.insereFilho(cBlumenau2, pedagogia2);

        NoArvoreNaria ed12 = new NoArvoreNaria("Estruturas de Dados I");
        NoArvoreNaria prog22 = new NoArvoreNaria("Programacao II");
        NoArvoreNaria bd2 = new NoArvoreNaria("Banco de Dados");
        arvore2.insereFilho(bcc2, ed12);
        arvore2.insereFilho(bcc2, prog22);
        arvore2.insereFilho(bcc2, bd2);

        NoArvoreNaria coord2 = new NoArvoreNaria("Coordenacao de Ensino");
        NoArvoreNaria biblioteca2 = new NoArvoreNaria("Biblioteca");
        arvore2.insereFilho(cCamboriu2, coord2);
        arvore2.insereFilho(cCamboriu2, biblioteca2);

        NoArvoreNaria adm2 = new NoArvoreNaria("admin.");
        arvore2.insereFilho(cAraquari2, adm2);

        System.out.println("arvores iguais? " + arvore.igualArvore(arvore2));

        arvore2.insereFilho(cAraquari2, new NoArvoreNaria("setor novo"));
        System.out.println("aarvores iguais apos alteracao? " + arvore.igualArvore(arvore2));
    }
}
