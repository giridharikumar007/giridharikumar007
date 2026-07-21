import com.sap.gateway.ip.core.customdev.util.Message;
import java.util.HashMap;
import com.sap.it.api.mapping.MappingContext;

def String addFormat(String[] a, String[] b, ResultList result, MappingContext context){
    //write your code here
    String format = "";
    
    if(b.length > 0){
        if(b[0].equals("*")){
            format = "<br>";
        }
        if(a.length > 0){
            result.addValue(a[0] + format);
        }
    } else {
        if(a.length > 0){
            result.addValue(a[0] + " ");
        }
    }
}
