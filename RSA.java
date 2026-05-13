<html>
<body>
    enter message :
<input id="n">
<button onclick="f()">RSA</button>
<p id="o"></p>
<script>
function f()
{
m = n.value;
c = (m**7)%33;
d = (c**3)%33;
o.innerHTML =
"Encrypted : " + c + "<br>" +
"Decrypted : " + d;
}
</script>
</body>
</html>