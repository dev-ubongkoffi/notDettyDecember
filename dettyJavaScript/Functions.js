
           (1)
           
function thank(name){
   console.log("Dear"  + name + ", thank you!");
}
thank("Ada");
console.log(typeof thank);

//output
Dear Ada, thank you

           
            (2)
            
function greet(name,mark) {
   console.log("Hello,"+ name + mark);
}
   
greet("Ada", "!");
greet("Tunde", "?");

//output
Ada!
Tunde?

               (3)

function area(w,h){
   console.log(w*h);
}
   
const total = area(4,5) + area(2,3);
console.log(total)

               (4)

function addprint(a,b) { console.log(a+b); }
function add(a, b) {return a+b;}
const x = addprint(2,3);
const y = add(2,3);
console.log(x,y);

//output
5
undefined   5


               (5)


function showTotal(n){
   console.log("Total: " + n);
}

function double(n){
  return n *2;
}

showTotal(double(21));

//output 42



//Exercise


(1) min(a,b) 
return the smaller number. min(0,10) gives 0 and min (0, -10) gives -10
(2) IsEven(n)
retun true for even numbers, fals otherwise, use % isEven(50) gives true, isEVen(75) gives false.
(3) Area of Rectangle (width, length)




function min(a,b){
   if (a < b){
   console.log(" a is the smallest number");
      }
   }







function area(w,h){
   console.log(w*h);
}
   
const total = area(4,5) + area(2,3);
console.log(total)


const fruits = ["cucumber", "carrot", "apple", "orange", "banana"];
console.log(fruits)
console.log(typeof (fruits))


const person ={
   name : "john",
   cohort : 34,
   age :45,
   school: "school - Two"
