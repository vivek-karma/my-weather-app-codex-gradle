import "./globals.css";
import type { ReactNode } from "react";

export const metadata = {
  title: "Weather Vault",
  description: "Store and explore daily regional weather history"
};

export default function RootLayout({ children }: { children: ReactNode }) {
  return (
    <html lang="en">
      <body>
        {children}
      </body>
    </html>
  );
}
