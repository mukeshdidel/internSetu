"use client"

import Link from "next/link"
import Card from "../ui/Card"
import { timeAgo } from "@/lib/utils/dateFormat"
import { callBackend } from "@/actions/backend-proxy"
import { Loader2 } from "lucide-react"
import { useEffect, useState } from "react"


type NotificationItem = {
  id: number
  title: string
  message: string
  type: string
  isRead: boolean
  actionUrl?: string
  createdAt: string
}

const NotificationDropDown = ({NotificationDropDownOpen, NotificationDropDownRef, onUnreadCountChange}: {NotificationDropDownOpen: boolean, NotificationDropDownRef: React.RefObject<HTMLDivElement | null>, onUnreadCountChange?: (count: number) => void}) => {

  const [notifications, setNotifications] = useState<NotificationItem[]>([])
  const [loading, setLoading] = useState(false)

  const loadNotifications = async () => {
    setLoading(true)
    try {
      const [notificationsRes, unreadCountRes] = await Promise.all([
        callBackend("/notifications"),
        callBackend("/notifications/unread-count"),
      ])

      if (notificationsRes.success && Array.isArray(notificationsRes.data)) {
        setNotifications(notificationsRes.data)
      }

      if (unreadCountRes.success && typeof unreadCountRes.data === "number") {
        onUnreadCountChange?.(unreadCountRes.data)
      }
    } finally {
      setLoading(false)
    }
  }

  useEffect(() => {
    if (NotificationDropDownOpen) {
      void loadNotifications()
    }
  }, [NotificationDropDownOpen])

  const handleNotificationClick = async (id: number) => {
    const notification = notifications.find((item) => item.id === id)
    if (!notification || notification.isRead) {
      return
    }

    await callBackend(`/notifications/${id}/read`, "POST")
    setNotifications((current) => current.map((item) => item.id === id ? { ...item, isRead: true } : item))

    const unreadCount = notifications.filter((item) => item.id !== id && !item.isRead).length
    onUnreadCountChange?.(unreadCount)
  }

  const unreadCount = notifications.filter((notification) => !notification.isRead).length


  return (
    <Card 
        ref={NotificationDropDownRef}
        className={`
            absolute right-0 mt-2 w-80
            bg-neutral-200 
            dark:bg-neutral-800
            ${NotificationDropDownOpen ? 'block' : 'hidden'}
        `}
    >
      <div className="flex items-center justify-between p-2">
        <h1 className="text-lg font-semibold" >Notifications</h1>
        <span className="text-xs text-neutral-500">{unreadCount} unread</span>
      </div>
      <div className="w-full border-t border-neutral-400 dark:border-neutral-500"></div>
      <div>
        {loading && (
          <div className="flex items-center gap-2 p-4 text-sm text-neutral-500">
            <Loader2 className="h-4 w-4 animate-spin" />
            Loading notifications...
          </div>
        )}
        {!loading && notifications.length === 0 && (
          <div className="p-4 text-sm text-neutral-500">No notifications yet.</div>
        )}
        {!loading && notifications.map((notification) => (
          <Link 
            href={notification.actionUrl || "/"} 
            key={notification.id} 
            onClick={() => { void handleNotificationClick(notification.id) }}
            className={`flex gap-2 items-center justify-between p-2 hover:bg-neutral-300 dark:hover:bg-neutral-700 ${notification.isRead ? "opacity-70" : ""}`}
          >
            <div className="flex gap-2 min-w-0">
              <div 
              className="bg-sky-700 text-white rounded-full w-8 h-8 flex items-center justify-center cursor-pointer shrink-0"
              >
                {notification.title?.slice(0, 1)?.toUpperCase() || "N"}
              </div>
              <div className="flex flex-col flex-1 min-w-0">
                <div className="text-sm font-medium truncate">{notification.title}</div>
                <div className="text-sm text-neutral-500 break-words">{notification.message}</div>
                <div className="text-xs text-neutral-500">{timeAgo(notification.createdAt)}</div>
              </div>
            </div>
            <div>
              {!notification.isRead && <div className="w-3 h-3 bg-blue-500 rounded-full"></div>}
            </div>
          </Link>
        ))}
      </div>
    </Card>
  )
}

export default NotificationDropDown