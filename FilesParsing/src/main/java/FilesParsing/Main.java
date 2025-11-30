package FilesParsing;

public class Main {
    public static void main(String[] args) {

        try {
            File[] files = new File[4];
            files[0] = new DocFile("j110-lab2-hiers.docx", 23212, "docx", 2);
            files[1] = new StaticImages("spb-map.png", 1703527, "image",
                    new Size(1024, 3072));
            files[2] = new MultiFiles("j110-lab2-hiers.mp3", 7893454, "audio",
                    "Eric Clapton, Pretty Girl", new Duration(0, 5, 8));
            files[3] = new VideoFiles("BackToTheFuture1.avi", 1470984192, "video",
                    "Back to the future I, 1985", new Duration(1, 48, 8),
                    new Size(640, 352));
            File.printAll(files);

            DocFile[] docFiles = new DocFile[3];
            docFiles[0] = new DocFile("j110.docx", 23212, "docx", 2);
            docFiles[1] = new DocFile("lab2.docx", 23212, "docx", 22);
            docFiles[2] = new DocFile("hiers.docx", 23212, "docx", 10);
            File.printAll(docFiles);    //т.к. класс DocFile наследует от File, то исходя из полиморфизма,
                                        // мы можем передавать массив младшего типа

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

    }
}
