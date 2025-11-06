<html>
<head>

</head>
<body>
<form method="post" action="FirstServlet">

        <label for="name">Name</label><br>
        <input id="name" type="text" placeholder="Enter Name" required="required" name="name"><br><br>

        <label for="email">Email</label><br>
        <input id="email" type="email" placeholder="Enter Email" required="required" name="email"><br><br>


        <label for="phone">Phone</label><br>
        <input id="phone" type="number" placeholder="Enter Number" required="required" name="phone"><br><br>

        <label for="add">Address</label><br>
        <textarea rows="7"  name="add" id="add"></textarea><br><br>

        <label for="gen">Gender</label ><br>
        <label for="">Male</label><input id="gen" type="radio" name="gender" value="Male">
        <label for="">Female</label><input id="gen" type="radio" name="gender" value="Female"><br><br>

        <label for="">Courses</label><br>
        <select name="course" id="">
            <option value="">...select courses...</option>
            <option value="Web Development">Web Development</option>
            <option value="Digital Marketing">Digital Marketing</option>
            <option value="Graphic Design">Graphic Design</option>
            <option value="Data Scientist">Data Scientist</option>
        </select><br><br>

        <label for="dob">DOB</label><br>
        <input id="dob" type="date" required="required" name="dob"><br><br>


        <button type="submit">Submit</button>

    </form>
</body>
</html>
