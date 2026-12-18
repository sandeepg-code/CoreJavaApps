package rnd.http.readwebpage;

import java.io.*;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class SampleWebPageRead {

    private final String SINGLE_ZERO = "0";
    private final String DOUBLE_ZERO = "00";
    private final String HYPHEN_TXT = "-";
    private final String DOT_TXT = ".";
    private final String UNDERSCORE_TXT = "_";
    private final String BG_TXT = "Bhagavad Gita";
    private final String SPAN_BG_TXT = "<span> Bhagavad Gita ";
    private final String SPAN_START_TXT = "<span>";
    private final String SPAN_END_TXT = "</span>";
    private final String EMPTY_STR = "";
    private final String MP3_EXTENSION = ".mp3";

    private static String chapter = null;
    private String baseURL = "https://www.holy-bhagavad-gita.org/public/audio/";
    private String targetDirectory = "D:\\Test\\Audio\\ch3\\";

    public static void main(String[] args) throws MalformedURLException {
        SampleWebPageRead sampleWebPageRead = new SampleWebPageRead();
        chapter = "3";
        sampleWebPageRead.webPageAccess(chapter);

        String baseURL = "https://www.holy-bhagavad-gita.org/public/audio/";
        String audioURL = "001_004-006.mp3";
        //String target = "D:\\Content\\eBooks\\04_GoodRead\\Spiritual\\Bhagavad-Gita\\BG-Sanskrit-Audio\\Chapter-1\\";
        String target = "D:\\Test\\Audio\\";
        //sampleWebPageRead.download(baseURL+audioURL, target+audioURL);
    }

    private void webPageAccess(String chapter) throws MalformedURLException {
        var url = new URL("https://www.holy-bhagavad-gita.org/chapter/"+chapter);
        List<String> verseList = new ArrayList<>();
        try (var br = new BufferedReader(new InputStreamReader(url.openStream()))) {

            String line;
            var sb = new StringBuilder();
            while ((line = br.readLine()) != null) {
                //System.out.println( (line.trim().startsWith("<a href=\"/chapter/")) );
                if (line.trim().startsWith(SPAN_BG_TXT)) {
                    //sb.append(line.trim());
                    //sb.append(System.lineSeparator());
                    verseList.add((line.trim().replaceAll(SPAN_START_TXT,EMPTY_STR).replaceAll(SPAN_END_TXT,EMPTY_STR)).trim());
                }
            }
            System.out.println(verseList);
            System.out.println(verseList.size());
            processVerseData(chapter, verseList);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void downloadBGAudio() throws MalformedURLException {
        //BG-1.4 Audio: https://www.holy-bhagavad-gita.org/public/audio/001_004.
        System.out.println("In downloadBGAudio() ... ");
        String audioURL = "001_004-006.mp3";
        //String target = "D:\\Content\\eBooks\\04_GoodRead\\Spiritual\\Bhagavad-Gita\\BG-Sanskrit-Audio\\Chapter-1\\";
        String target = "D:\\Test\\Audio\\";
        System.out.println("Download URL: " + (baseURL+audioURL));
        URL url = new URL(baseURL+audioURL);
        try (InputStream in = url.openStream();
             ReadableByteChannel rbc = Channels.newChannel(in);
             FileOutputStream fos = new FileOutputStream(audioURL)) {
            fos.getChannel().transferFrom(rbc, 0, Long.MAX_VALUE);
            Files.copy(in, Paths.get(target));

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void download(String address, String localFileName) {
        OutputStream out = null;
        URLConnection conn = null;
        InputStream in = null;

        try {
            URL url = new URL(address);
            out = new BufferedOutputStream(new FileOutputStream(localFileName));
            conn = url.openConnection();
            in = conn.getInputStream();
            byte[] buffer = new byte[1024];

            int numRead;
            long numWritten = 0;

            while ((numRead = in.read(buffer)) != -1) {
                out.write(buffer, 0, numRead);
                numWritten += numRead;
            }

            System.out.println(localFileName + "\t" + numWritten);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            try {
                if (in != null) {
                    in.close();
                }
                if (out != null) {
                    out.close();
                }
            }
            catch (IOException ioe) {
                ioe.printStackTrace();
            }
        }
    }

    private void processVerseData(String chapter, List<String> verseList) {
        List<String> audioUrls = new ArrayList<>();
        String tmpAddress = null;
        String tmpVerseNo = null;
        for (String verse:verseList) {
            verse = verse.replaceAll(BG_TXT,EMPTY_STR).trim();
            //System.out.println(verse);

            if (verse.contains(" – ")) {
                /*char verseChar[] = new char[verse.length()];
                for (int i=0; i<verse.length(); i++) {
                    if (verse.charAt(i) == '–') {
                        verseChar[i] = verse.charAt(i);
                        System.out.println(i + " : " + verseChar[i]);
                    }
                }*/

                String[] multiVerse = verse.split("–");
                int multiVerseLen = multiVerse.length;
                String combinedVerseNumber = null;
                // https://www.holy-bhagavad-gita.org/public/audio/002_042-043.mp3
                if (multiVerseLen > 1) {
                    //System.out.println(verse + " ==> " + " [" + multiVerse[0].trim() + "," + multiVerse[1].trim() + "]");
                    /*combinedVerseNumber = "00"+chapter+"_"+buildCombinedVerse(chapter, multiVerse[0], multiVerse[1])+".mp3"; //multiVerse[0].trim().replaceAll(chapter+".", "");
                    System.out.println(combinedVerseNumber);*/

                    combinedVerseNumber = DOUBLE_ZERO + chapter + UNDERSCORE_TXT + appendZero(multiVerse[0].trim().replaceAll(chapter+DOT_TXT,EMPTY_STR))
                            + HYPHEN_TXT + appendZero(multiVerse[1].trim().replaceAll(chapter+DOT_TXT, EMPTY_STR));
                    //System.out.println(baseURL+combinedVerseNumber+MP3_EXTENSION);
                    //System.out.println("Required: https://www.holy-bhagavad-gita.org/public/audio/002_042-043.mp3");
                    //audioUrls.add(baseURL+combinedVerseNumber+MP3_EXTENSION);
                    tmpVerseNo = combinedVerseNumber+MP3_EXTENSION;
                    tmpAddress = baseURL+combinedVerseNumber+MP3_EXTENSION;
                    downloadVerseAudio(chapter,tmpAddress, tmpVerseNo);
                } else {
                    System.out.println("Something went wrong while processing multiple verses :: " + verse);
                }
            } else {
                    //System.out.println(baseURL + appendZero(chapter) + UNDERSCORE_TXT + appendZero(verse.trim().replaceAll(chapter+DOT_TXT,EMPTY_STR)) + MP3_EXTENSION);
                    //audioUrls.add(baseURL + DOUBLE_ZERO + appendZero(chapter) + UNDERSCORE_TXT + appendZero(verse) + MP3_EXTENSION);

                    tmpVerseNo = appendZero(verse.trim().replaceAll(chapter+DOT_TXT,EMPTY_STR)) + MP3_EXTENSION;
                    tmpAddress = baseURL + appendZero(chapter) + UNDERSCORE_TXT + tmpVerseNo; //appendZero(verse.trim().replaceAll(chapter+DOT_TXT,EMPTY_STR)) + MP3_EXTENSION;
                    downloadVerseAudio(chapter,tmpAddress,tmpVerseNo);
            }
        }
    }

    private String appendZero(String verseNumber) {
        if (verseNumber.length() == 1)
            return DOUBLE_ZERO+verseNumber;
        else
            return  SINGLE_ZERO+verseNumber;
    }

    private String buildCombinedVerse(String chapter, String verse1, String verse2) {
        String combinedVerse = null;
        String tmpVerseNumber = verse1.trim().replaceAll(chapter+".", "");
        System.out.println(tmpVerseNumber.length() + " ** " + tmpVerseNumber);
        if (tmpVerseNumber.length() == 1)
            tmpVerseNumber = "00"+tmpVerseNumber;
        else
            tmpVerseNumber = "0"+tmpVerseNumber;
        System.out.println("updated tmpVerseNumber: " + tmpVerseNumber);
        combinedVerse = tmpVerseNumber;
        tmpVerseNumber = verse2.trim().replaceAll(chapter+".", "");
        System.out.println(tmpVerseNumber.length() + " ** " + tmpVerseNumber);
        if (tmpVerseNumber.length() == 1)
            tmpVerseNumber = "00"+tmpVerseNumber;
        else
            tmpVerseNumber = "0"+tmpVerseNumber;
        System.out.println("updated tmpVerseNumber: " + tmpVerseNumber);

        combinedVerse = combinedVerse + "-" + tmpVerseNumber;
        return combinedVerse;
    }

    private void downloadVerseAudio(String chapter, String address, String verseNumber) {
            OutputStream out = null;
            URLConnection conn = null;
            InputStream in = null;
            System.out.println("downloadVerseAudio(): " + address + " -- " + verseNumber);
            try {
                URL url = new URL(address);
                out = new BufferedOutputStream(new FileOutputStream(targetDirectory+appendZero(chapter)+UNDERSCORE_TXT+verseNumber));
                conn = url.openConnection();
                in = conn.getInputStream();
                byte[] buffer = new byte[1024];

                int numRead;
                long numWritten = 0;

                while ((numRead = in.read(buffer)) != -1) {
                    out.write(buffer, 0, numRead);
                    numWritten += numRead;
                }

                System.out.println((targetDirectory+verseNumber) + "\t" + numWritten);
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
            finally {
                try {
                    if (in != null) {
                        in.close();
                    }
                    if (out != null) {
                        out.close();
                    }
                }
                catch (IOException ioe) {
                    ioe.printStackTrace();
                }
            }
    }

}
