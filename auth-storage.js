(function (global) {
  const STORAGE_KEY = 'secure-web-users';

  function loadUsers() {
    try {
      const data = localStorage.getItem(STORAGE_KEY);
      return data ? JSON.parse(data) : [];
    } catch (error) {
      return [];
    }
  }

  function saveUsers(users) {
    localStorage.setItem(STORAGE_KEY, JSON.stringify(users));
  }

  function registerUser(email, password) {
    const normalizedEmail = String(email || '').trim().toLowerCase();
    const normalizedPassword = String(password || '').trim();

    if (!normalizedEmail || !normalizedPassword) {
      return { success: false, message: 'Email dan password wajib diisi.' };
    }

    if (normalizedPassword.length < 6) {
      return { success: false, message: 'Password minimal 6 karakter.' };
    }

    const users = loadUsers();
    const exists = users.some((user) => user.email === normalizedEmail);

    if (exists) {
      return { success: false, message: 'Email sudah terdaftar.' };
    }

    users.push({
      email: normalizedEmail,
      password: normalizedPassword,
      createdAt: Date.now()
    });

    saveUsers(users);
    return { success: true, message: 'Akun berhasil dibuat. Silakan login.' };
  }

  function loginUser(email, password) {
    const normalizedEmail = String(email || '').trim().toLowerCase();
    const normalizedPassword = String(password || '').trim();

    if (!normalizedEmail || !normalizedPassword) {
      return { success: false, message: 'Email dan password wajib diisi.' };
    }

    const users = loadUsers();
    const user = users.find((item) => item.email === normalizedEmail && item.password === normalizedPassword);

    if (!user) {
      return { success: false, message: 'Email atau password salah.' };
    }

    return { success: true, user };
  }

  global.AuthStorage = {
    registerUser,
    loginUser,
    loadUsers
  };
})(window);
