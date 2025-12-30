package JDBCAutomation;

import java.io.File;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.testng.annotations.Test;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class XMLDataReading {

	@Test
	public void test1() {
		try   
		{  
		//creating a constructor of file class and parsing an XML file  
		File file = new File("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\employeerecords.xml");  
		//an instance of factory that gives a document builder  
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();  
		//an instance of builder to parse the specified xml file  
		DocumentBuilder db = dbf.newDocumentBuilder();  
		Document doc = db.parse(file);  
		doc.getDocumentElement().normalize();  
		System.out.println("Root element: " + doc.getDocumentElement().getNodeName());  
		NodeList nodeList = doc.getElementsByTagName("student"); 
		System.out.println(nodeList.item(0).getNodeName()+ " " + nodeList.item(0).getNodeValue());
		// nodeList is not iterable, so we are using for loop  
		for (int itr = 0; itr < nodeList.getLength(); itr++)   
		{  
		Node node = nodeList.item(itr);  
		System.out.println("\nNode Name :" + node.getNodeName());  
		if (node.getNodeType() == Node.ELEMENT_NODE)   
		{  
		Element eElement = (Element) node;  
		System.out.println("Student id: "+ eElement.getElementsByTagName("id").item(0).getTextContent());  
		System.out.println("First Name: "+ eElement.getElementsByTagName("firstname").item(0).getTextContent());  
		System.out.println("Last Name: "+ eElement.getElementsByTagName("lastname").item(0).getTextContent());  
		System.out.println("Subject: "+ eElement.getElementsByTagName("subject").item(0).getTextContent());  
		System.out.println("Marks: "+ eElement.getElementsByTagName("marks").item(0).getTextContent());  
		}  
		}  
		}   
		catch (Exception e)   
		{  
		e.printStackTrace();  
		}  
		} 
	
	@Test
	public void test2() {
		
		
		try {
            // Load the XML file
            File xmlFile = new File("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\podata.xml"); // Specify the path to your XML file
            DocumentBuilderFactory documentFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder documentBuilder = documentFactory.newDocumentBuilder();
            Document document = documentBuilder.parse(xmlFile);

            // Normalize the XML structure
            document.getDocumentElement().normalize();

            // Get all elements by tag name (e.g., "datasource")
            NodeList nodeList = document.getElementsByTagName("concurrency");

            // Iterate through the node list
            for (int i = 0; i < nodeList.getLength(); i++) {
                Node node = nodeList.item(i);
                
                // Check if the node is an element node
                if (node.getNodeType() == Node.ELEMENT_NODE) {
                    // Cast to Element to get specific methods
                    Element element = (Element) node;
                    
                    // Fetch and print the node value
                    String nodeValue = node.getFirstChild().getNodeValue();
                    System.out.println("Node Value: " + nodeValue);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
	}

	}


