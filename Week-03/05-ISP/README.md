# ISP · PARA · Java Advanced

Hapni terminalin në dosjen e gjuhës që zgjidhni.

| Dosja | Mjedisi | Ekzekutimi |
|---|---|---|
| Java | JDK 21 | `javac -encoding UTF-8 -d out "@sources.txt"` pastaj `java -cp out lab.ISPPara` |
| CSharp | .NET SDK 8 | `dotnet run` |
| Python | Python 3.10+ | `python main.py` ose `python3 main.py` |

Në Java shtoni në sources.txt skedarët e rinj dhe hiqni emrat e skedarëve të fshirë. Në C# dhe Python nisni nga Program.cs dhe main.py. Hyrja Java është lab/ISPPara.java.

Student1 paguan 9 000 centë për vendin e fundit. Student2 merr FULL. Pagesat dhe njoftimet simulohen në memorie.

Ndërfaqja Booking përmban vetëm rezervimin, ndërsa Administration përmban menaxhimin e vendeve dhe numërimin e rezervimeve. StudentScreen përdor Booking dhe AdminScreen përdor Administration. StudentOnly zbaton vetëm Booking, prandaj mund të përdoret nga ekrani i studentit pa pasur metoda administrative të pambështetura.
