function deleteAccount() {
    var userEmail = document.getElementById('userEmail').value;
    var enteredEmail = document.getElementById('email').value;
    if (userEmail === enteredEmail) {
        const myModal = new bootstrap.Modal(document.getElementById('deleteModal'));
        myModal.show();
    } else  {
        document.getElementById('deleteForm').submit();
    }
}