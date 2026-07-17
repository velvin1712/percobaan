(function (global) {
  function generateCode(length = 6) {
    const chars = 'ABCDEFGHJKLMNPQRSTUVWXYZ23456789';
    let code = '';
    for (let i = 0; i < length; i += 1) {
      code += chars.charAt(Math.floor(Math.random() * chars.length));
    }
    return code;
  }

  function createVerificationSession(email) {
    const code = generateCode();
    const session = {
      email: String(email || '').trim().toLowerCase(),
      code,
      used: false,
      createdAt: Date.now()
    };

    const key = 'secure-web-verification';
    const existing = JSON.parse(localStorage.getItem(key) || '[]');
    existing.push(session);
    localStorage.setItem(key, JSON.stringify(existing));
    return session;
  }

  function getActiveVerification(email) {
    const key = 'secure-web-verification';
    const sessions = JSON.parse(localStorage.getItem(key) || '[]');
    return sessions.find((item) => item.email === String(email || '').trim().toLowerCase() && !item.used) || null;
  }

  function verifyCode(email, code) {
    const session = getActiveVerification(email);
    if (!session) {
      return { success: false, message: 'Tidak ada kode aktif untuk email ini.' };
    }

    const normalizedInput = String(code || '').trim().toUpperCase();
    const normalizedCode = String(session.code || '').trim().toUpperCase();

    if (normalizedInput !== normalizedCode) {
      return { success: false, message: 'Kode verifikasi salah. Periksa kembali kode yang Anda masukkan.' };
    }

    const key = 'secure-web-verification';
    const sessions = JSON.parse(localStorage.getItem(key) || '[]');
    const updated = sessions.map((item) => {
      if (item.email === String(email || '').trim().toLowerCase() && !item.used) {
        return { ...item, used: true };
      }
      return item;
    });
    localStorage.setItem(key, JSON.stringify(updated));

    return { success: true, message: 'Kode verifikasi benar.' };
  }

  function buildMailtoLink(email, code) {
    const address = encodeURIComponent(String(email || '').trim().toLowerCase());
    const subject = encodeURIComponent('Kode verifikasi web');
    const body = encodeURIComponent(`Kode verifikasi Anda: ${code}\nMasukkan kode ini pada halaman verifikasi.`);
    return `mailto:${address}?subject=${subject}&body=${body}`;
  }

  function sendVerificationEmail(email, code) {
    const link = buildMailtoLink(email, code);
    window.location.href = link;
    return link;
  }

  global.Verification = {
    createVerificationSession,
    getActiveVerification,
    verifyCode,
    buildMailtoLink,
    sendVerificationEmail
  };
})(window);
