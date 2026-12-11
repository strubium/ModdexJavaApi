

# FileBatchLookupResponseDataSha1Value

## anyOf schemas
* [FileMatch](FileMatch.md)

NOTE: this class is nullable.

## Example
```java
// Import classes:
import com.strubium.moddex.model.FileBatchLookupResponseDataSha1Value;
import com.strubium.moddex.model.FileMatch;

public class Example {
    public static void main(String[] args) {
        FileBatchLookupResponseDataSha1Value exampleFileBatchLookupResponseDataSha1Value = new FileBatchLookupResponseDataSha1Value();

        // create a new FileMatch
        FileMatch exampleFileMatch = new FileMatch();
        // set FileBatchLookupResponseDataSha1Value to FileMatch
        exampleFileBatchLookupResponseDataSha1Value.setActualInstance(exampleFileMatch);
        // to get back the FileMatch set earlier
        FileMatch testFileMatch = (FileMatch) exampleFileBatchLookupResponseDataSha1Value.getActualInstance();
    }
}
```


