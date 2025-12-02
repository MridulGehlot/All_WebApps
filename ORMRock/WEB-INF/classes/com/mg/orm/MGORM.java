package com.mg.orm;
import com.mg.orm.annotation.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;

public class MGORM {
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            new MGORM().createAndShowGUI();
        });
    }

    private void createAndShowGUI() {
        JFrame frame = new JFrame("MGORM Generator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 280);
        frame.setLayout(new GridLayout(3, 1));

        JPanel pkgPanel = new JPanel();
        pkgPanel.add(new JLabel("Enter package name:"));
        JTextField pkgField = new JTextField(20);
        pkgPanel.add(pkgField);
        frame.add(pkgPanel);

        JPanel folderPanel = new JPanel();
        JButton btnSelectFolder = new JButton("Select Folder To Save");
        JLabel lblSelectedFolder = new JLabel("No folder selected");
        folderPanel.add(btnSelectFolder);
        folderPanel.add(lblSelectedFolder);
        frame.add(folderPanel);

        JPanel generatePanel = new JPanel();
        JButton btnGenerate = new JButton("Generate Code & JAR");
        btnGenerate.setEnabled(false);
        generatePanel.add(btnGenerate);
        frame.add(generatePanel);

        final File[] selectedFolder = new File[1];

        btnSelectFolder.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            chooser.setCurrentDirectory(new File("."));
            chooser.setDialogTitle("Select Folder to Save Generated Files");
            chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
            chooser.setAcceptAllFileFilterUsed(false);

            int returnVal = chooser.showOpenDialog(frame);
            if (returnVal == JFileChooser.APPROVE_OPTION) {
                selectedFolder[0] = chooser.getSelectedFile();
                lblSelectedFolder.setText(selectedFolder[0].getAbsolutePath());
                btnGenerate.setEnabled(true);
            }
        });

btnGenerate.addActionListener(e -> {
    String pkgName = pkgField.getText().trim();
    if (pkgName.isEmpty()) {
        JOptionPane.showMessageDialog(frame, "Please enter a package name.", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    if (selectedFolder[0] == null) {
        JOptionPane.showMessageDialog(frame, "Please select a folder to save files.", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    try {
        MGORMGenerator generator = new MGORMGenerator();
        generator.generate(pkgName, selectedFolder[0]);
        compileAndCreateJar(selectedFolder[0], pkgName);
        JOptionPane.showMessageDialog(frame, "Generation and JAR creation completed.");
        System.exit(0);  // Terminate program after completion
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        ex.printStackTrace();
    }
});

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void compileAndCreateJar(File outputFolder, String pkgName) throws Exception {
        // Gather all .java files recursively
        java.util.List<String> javaFiles = new java.util.ArrayList<>();
        gatherJavaFiles(outputFolder, javaFiles);
        if (javaFiles.isEmpty()) {
            throw new Exception("No java files found to compile.");
        }

        // Compile source files
        java.util.List<String> compileCmd = new java.util.ArrayList<>();
        compileCmd.add("javac");


//modification Needed
// Modification Needed
String libPath = "d:\\tomcat9\\webapps\\ORMRock\\WEB-INF\\lib\\";
String classesPath = "d:\\tomcat9\\webapps\\ORMRock\\WEB-INF\\classes\\";
String classpath = libPath + "*;" + classesPath + ";.";

// Add -classpath option and jars
compileCmd.add("-classpath");
compileCmd.add(classpath);


        compileCmd.add("-d");
        compileCmd.add(outputFolder.getAbsolutePath());
        compileCmd.addAll(javaFiles);
        ProcessBuilder pbCompile = new ProcessBuilder(compileCmd);
        pbCompile.redirectErrorStream(true);
        Process compileProcess = pbCompile.start();
        compileProcess.getInputStream().transferTo(System.out);
        int exitCode = compileProcess.waitFor();
        if (exitCode != 0) {
            throw new Exception("Compilation failed with exit code " + exitCode);
        }

        // Gather .class files to package
        java.util.List<String> classFiles = new java.util.ArrayList<>();
        gatherClassFiles(outputFolder, classFiles);

        if (classFiles.isEmpty()) {
            throw new Exception("No class files found for JAR creation.");
        }

        // Build jar command: jar cf mgorm_generated.jar (with relative paths)
        java.util.List<String> jarCmd = new java.util.ArrayList<>();
        jarCmd.add("jar");
        jarCmd.add("cf");

File libFolder = new File(System.getProperty("user.dir"), "lib");
if (!libFolder.exists()) libFolder.mkdirs();
String jarPath = new File(libFolder, "mgorm_generated.jar").getAbsolutePath();


        //String jarPath = new File(outputFolder, "mgorm_generated.jar").getAbsolutePath();
        jarCmd.add(jarPath);

        // Relative path names of class files for jar
        for (String classFilePath : classFiles) {
            String relPath = new File(outputFolder.getAbsolutePath()).toURI().relativize(new File(classFilePath).toURI()).getPath();
            jarCmd.add(relPath);
        }

        ProcessBuilder pbJar = new ProcessBuilder(jarCmd);
        pbJar.directory(outputFolder);
        pbJar.redirectErrorStream(true);
        Process jarProcess = pbJar.start();
        jarProcess.getInputStream().transferTo(System.out);
        exitCode = jarProcess.waitFor();
        if (exitCode != 0) {
            throw new Exception("JAR creation failed with exit code " + exitCode);
        }
    }

    private void gatherJavaFiles(File folder, java.util.List<String> javaFiles) {
        File[] files = folder.listFiles();
        if (files == null) return;
        for (File f : files) {
            if (f.isDirectory()) {
                gatherJavaFiles(f, javaFiles);
            } else if (f.getName().endsWith(".java")) {
                javaFiles.add(f.getAbsolutePath());
            }
        }
    }

    private void gatherClassFiles(File folder, java.util.List<String> classFiles) {
        File[] files = folder.listFiles();
        if (files == null) return;
        for (File f : files) {
            if (f.isDirectory()) {
                gatherClassFiles(f, classFiles);
            } else if (f.getName().endsWith(".class")) {
                classFiles.add(f.getAbsolutePath());
            }
        }
    }
}
